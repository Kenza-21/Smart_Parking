package com.emsi.paymentservice.domain.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record TransactionResponse(
        UUID transactionId, UUID paymentId, BigDecimal amount,
        String status, String provider, String providerRef, Instant createdAt
) {}