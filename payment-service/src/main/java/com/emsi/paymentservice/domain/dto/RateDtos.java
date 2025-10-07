package com.emsi.paymentservice.domain.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record RateRequest(
        @NotBlank String zoneCode,
        @NotNull @Positive BigDecimal hourlyRate,
        LocalDate validFrom,
        LocalDate validTo
) {}
public record RateResponse(UUID id, String zoneCode, BigDecimal hourlyRate, LocalDate validFrom, LocalDate validTo) {}