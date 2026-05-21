package uff.gemesio.ugo.checkin_service.service;

import uff.gemesio.ugo.checkin_service.dto.CheckinRequest;
import uff.gemesio.ugo.checkin_service.dto.CheckinResponse;
import uff.gemesio.ugo.checkin_service.dto.CheckoutRequest;
import uff.gemesio.ugo.checkin_service.dto.OccupancyResponse;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CheckinService {

    Mono<CheckinResponse> createCheckin(CheckinRequest request);

    Mono<CheckinResponse> checkout(CheckoutRequest request);

    Flux<CheckinResponse> findByUserId(String userId);

    Mono<OccupancyResponse> getOccupancy(String location);

    Flux<CheckinResponse> getHistoryByLocation(String location);
}
