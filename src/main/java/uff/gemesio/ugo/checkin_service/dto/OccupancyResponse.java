package uff.gemesio.ugo.checkin_service.dto;

import java.time.Instant;

public record OccupancyResponse(
        String location,
        Long occupied,
        Instant timestamp) {
}
