package com.emsi.paymentservice.domain.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.UUID;

public record ChargeRequest(
        @NotNull UUID reservationId,
        @NotBlank String zoneCode,
        @Positive long durationMinutes
) {}
public record PaymentResponse(UUID paymentId, UUID reservationId, BigDecimal amount, String status) {}