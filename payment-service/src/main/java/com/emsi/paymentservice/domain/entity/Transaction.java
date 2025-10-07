package com.emsi.paymentservice.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "payment_transaction")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Transaction {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "uuid")
    private UUID id;

    /** Paiement parent */
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_id", nullable = false)
    private Payment payment;

    /** Montant effectivement traité par le PSP */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    /** PENDING/SUCCESS/FAILED */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionStatus status = TransactionStatus.PENDING;

    /** Fournisseur (SIMULATED, STRIPE, PAYPAL, …) */
    @Column(nullable = false, length = 32)
    private String provider = "SIMULATED";

    /** Référence retournée par le PSP */
    @Column(length = 64)
    private String providerRef;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();
}
