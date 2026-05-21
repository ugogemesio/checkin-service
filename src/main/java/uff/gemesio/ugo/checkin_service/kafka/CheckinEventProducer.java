package uff.gemesio.ugo.checkin_service.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import uff.gemesio.ugo.checkin_service.dto.CheckinEventMessage;

import reactor.core.publisher.Mono;

@Component
public class CheckinEventProducer {

    private static final Logger log = LoggerFactory.getLogger(CheckinEventProducer.class);

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public CheckinEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public Mono<Void> publishEvent(CheckinEventMessage event, String topic) {
        return Mono.fromFuture(kafkaTemplate.send(topic, event))
                .doOnSuccess(result -> log.debug("Published event [{}] to topic [{}]", event.eventType(), topic))
                .doOnError(ex -> log.error("Failed to publish event [{}] to topic [{}]", event.eventType(), topic, ex))
                .then();
    }
}
