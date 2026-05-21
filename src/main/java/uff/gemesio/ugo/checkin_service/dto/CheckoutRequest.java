package uff.gemesio.ugo.checkin_service.dto;

import jakarta.validation.constraints.NotBlank;

public record CheckoutRequest(
        @NotBlank(message = "checkinId is required") String checkinId) {
}
