package uff.gemesio.ugo.checkin_service.dto;

import java.time.Instant;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CheckinResponse(
        String id,
        String userId,
        String location,
        Instant checkinTime,
        Instant checkoutTime,
        String status,
        Map<String, Object> metadata,
        Instant createdAt) {
}
