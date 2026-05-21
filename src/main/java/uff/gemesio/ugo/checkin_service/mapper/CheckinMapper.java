package uff.gemesio.ugo.checkin_service.mapper;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;

import uff.gemesio.ugo.checkin_service.document.CheckinDocument;
import uff.gemesio.ugo.checkin_service.dto.CheckinEventMessage;
import uff.gemesio.ugo.checkin_service.dto.CheckinResponse;

@Component
public class CheckinMapper {

    public CheckinResponse toResponse(CheckinDocument document) {
        return new CheckinResponse(
                document.getId(),
                document.getUserId(),
                document.getLocation(),
                document.getCheckinTime(),
                document.getCheckoutTime(),
                document.getStatus(),
                document.getMetadata(),
                document.getCreatedAt());
    }

    public CheckinEventMessage toEvent(CheckinDocument document, String eventType, String traceId) {

        Map<String, Object> payload = new HashMap<>();

        payload.put("checkinId", document.getId());
        payload.put("userId", document.getUserId());
        payload.put("location", document.getLocation());
        payload.put("checkinTime", document.getCheckinTime());
        payload.put("checkoutTime", document.getCheckoutTime());
        payload.put("status", document.getStatus());
        payload.put("metadata", document.getMetadata());

        return new CheckinEventMessage(
                eventType,
                document.getCreatedAt(),
                traceId,
                payload
        );
    }
}