package uff.gemesio.ugo.checkin_service.dto;

import java.time.Instant;

public record ErrorResponse(
        Instant timestamp,
        String error,
        String reason,
        String traceId) {
}
