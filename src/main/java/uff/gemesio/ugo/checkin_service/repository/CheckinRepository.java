package uff.gemesio.ugo.checkin_service.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import uff.gemesio.ugo.checkin_service.document.CheckinDocument;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface CheckinRepository extends ReactiveMongoRepository<CheckinDocument, String> {

    Flux<CheckinDocument> findByUserId(String userId);

    Flux<CheckinDocument> findByLocation(String location);

    Mono<Long> countByLocationAndStatus(String location, String status);
}
