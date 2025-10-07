package com.emsi.paymentservice.domain.dto;

import java.time.Instant;
import java.util.UUID;

public record ReceiptResponse(UUID receiptId, UUID transactionId, String reference, Instant issuedAt) {}