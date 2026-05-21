package uff.gemesio.ugo.checkin_service.controller;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import uff.gemesio.ugo.checkin_service.dto.CheckinRequest;
import uff.gemesio.ugo.checkin_service.dto.CheckinResponse;
import uff.gemesio.ugo.checkin_service.dto.CheckoutRequest;
import uff.gemesio.ugo.checkin_service.dto.OccupancyResponse;
import uff.gemesio.ugo.checkin_service.service.CheckinService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/checkins")
@Validated
public class CheckinController {

    private final CheckinService service;

    public CheckinController(CheckinService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<CheckinResponse> createCheckin(@Valid @RequestBody CheckinRequest request) {
        return service.createCheckin(request);
    }

    @PostMapping("/checkout")
    public Mono<CheckinResponse> checkout(@Valid @RequestBody CheckoutRequest request) {
        return service.checkout(request);
    }

    @GetMapping("/user/{userId}")
    public Flux<CheckinResponse> findByUser(@PathVariable String userId) {
        return service.findByUserId(userId);
    }

    @GetMapping("/occupancy/{location}")
    public Mono<OccupancyResponse> getOccupancy(@PathVariable String location) {
        return service.getOccupancy(location);
    }

    @GetMapping("/history/{location}")
    public Flux<CheckinResponse> getHistory(@PathVariable String location) {
        return service.getHistoryByLocation(location);
    }
}
