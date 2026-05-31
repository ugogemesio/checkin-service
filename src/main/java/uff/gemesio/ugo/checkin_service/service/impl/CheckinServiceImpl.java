package uff.gemesio.ugo.checkin_service.service.impl;

import java.time.Instant;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import uff.gemesio.ugo.checkin_service.config.KafkaTopicProperties;
import uff.gemesio.ugo.checkin_service.dto.CheckinEventMessage;
import uff.gemesio.ugo.checkin_service.dto.CheckinRequest;
import uff.gemesio.ugo.checkin_service.dto.CheckinResponse;
import uff.gemesio.ugo.checkin_service.dto.CheckoutRequest;
import uff.gemesio.ugo.checkin_service.dto.OccupancyResponse;
import uff.gemesio.ugo.checkin_service.exception.BusinessException;
import uff.gemesio.ugo.checkin_service.grpc.AiRecommendationClient;
import uff.gemesio.ugo.checkin_service.kafka.CheckinEventProducer;
import uff.gemesio.ugo.checkin_service.mapper.CheckinMapper;
import uff.gemesio.ugo.checkin_service.repository.CheckinRepository;
import uff.gemesio.ugo.checkin_service.document.CheckinDocument;
import uff.gemesio.ugo.checkin_service.service.CheckinService;
import uff.gemesio.ugo.checkin_service.util.TraceIdUtil;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@Transactional
public class CheckinServiceImpl implements CheckinService {

    private final CheckinRepository repository;
    private final CheckinMapper mapper;
    private final CheckinEventProducer producer;
    private final KafkaTopicProperties topicProperties;
    private final AiRecommendationClient aiRecommendationClient;

    public CheckinServiceImpl(CheckinRepository repository,
                              CheckinMapper mapper,
                              CheckinEventProducer producer,
                              KafkaTopicProperties topicProperties,
                              AiRecommendationClient aiRecommendationClient) {
        this.repository = repository;
        this.mapper = mapper;
        this.producer = producer;
        this.topicProperties = topicProperties;
        this.aiRecommendationClient = aiRecommendationClient;
    }

    @Override
    public Mono<CheckinResponse> createCheckin(CheckinRequest request) {

        CheckinDocument document = CheckinDocument.builder()
                .userId(request.userId())
                .location(request.location())
                .checkinTime(Instant.now())
                .status("CHECKED_IN")
                .metadata(request.metadata())
                .createdAt(Instant.now())
                .build();

        return repository.save(document)
                .flatMap(saved -> {

                    CheckinResponse response = mapper.toResponse(saved);

                    CheckinEventMessage event =
                            mapper.toEvent(saved, "CHECKIN_CREATED", TraceIdUtil.traceId());

                    Mono<Void> publishToKafka = producer.publishEvent(event, topicProperties.checkinCreated())
                            .doOnSuccess(v -> System.out.println("Evento enviado ao Kafka com sucesso"))
                            .doOnError(error -> System.err.println("Erro ao enviar evento Kafka: " + error.getMessage()))
                            .onErrorResume(error -> Mono.empty());

                    Mono<Void> aiRecommendation = Mono.fromCallable(() ->
                                    aiRecommendationClient.recommend(saved.getUserId(), saved.getLocation(), saved.getCheckinTime()))
                            .doOnSuccess(recommendation -> System.out.println("AI recommendation: " + recommendation))
                            .doOnError(error -> System.err.println("Erro ao consultar AI: " + error.getMessage()))
                            .onErrorResume(error -> Mono.empty())
                            .then();

                    return publishToKafka
                            .then(aiRecommendation)
                            .thenReturn(response);
                });
    }

    @Override
    public Mono<CheckinResponse> checkout(CheckoutRequest request) {
        return repository.findById(request.checkinId())
                .switchIfEmpty(Mono.error(new BusinessException("Checkin not found", "CHECKIN_NOT_FOUND")))
                .flatMap(existing -> {
                    if ("CHECKED_OUT".equals(existing.getStatus())) {
                        return Mono.error(new BusinessException("Checkin already closed", "CHECKIN_ALREADY_CLOSED"));
                    }
                    existing.setCheckoutTime(Instant.now());
                    existing.setStatus("CHECKED_OUT");
                    return repository.save(existing)
                            .flatMap(saved -> {
                                CheckinResponse response = mapper.toResponse(saved);
                                CheckinEventMessage event = mapper.toEvent(saved, "CHECKOUT_CREATED", TraceIdUtil.traceId());
                                return producer.publishEvent(event, topicProperties.checkoutCreated())
                                        .thenReturn(response);
                            });
                });
    }

    @Override
    public Flux<CheckinResponse> findByUserId(String userId) {
        return repository.findByUserId(userId)
                .map(mapper::toResponse);
    }

    @Override
    public Mono<OccupancyResponse> getOccupancy(String location) {
        return repository.countByLocationAndStatus(location, "CHECKED_IN")
                .map(count -> new OccupancyResponse(location, count, Instant.now()));
    }

    @Override
    public Flux<CheckinResponse> getHistoryByLocation(String location) {
        return repository.findByLocation(location)
                .map(mapper::toResponse);
    }
}
