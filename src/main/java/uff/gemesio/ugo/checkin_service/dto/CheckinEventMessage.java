package uff.gemesio.ugo.checkin_service.dto;

import java.time.Instant;
import java.util.Map;

public record CheckinEventMessage(
        String eventType,
        Instant timestamp,
        String traceId,
        Map<String, Object> payload) {
}
