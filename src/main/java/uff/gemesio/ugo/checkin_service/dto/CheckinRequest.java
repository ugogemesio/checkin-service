package uff.gemesio.ugo.checkin_service.dto;

import java.util.Map;

import org.springframework.lang.Nullable;

import jakarta.validation.constraints.NotBlank;

public record CheckinRequest(
        @NotBlank(message = "userId is required") String userId,
        @NotBlank(message = "location is required") String location,
        @Nullable Map<String, Object> metadata) {
}
