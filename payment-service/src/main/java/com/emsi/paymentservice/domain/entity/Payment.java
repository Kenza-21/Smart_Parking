package com.emsi.paymentservice.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "payment")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Payment {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "uuid")
    private UUID id;

    /** Référence vers la réservation (UUID provenant du service réservation) */
    @Column(nullable = false, columnDefinition = "uuid")
    private UUID reservationId;

    /** Montant total facturé (utile pour affichage rapide) */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    /** Statut métier “agrégé” du paiement (optionnel si tu préfères te baser uniquement sur Transaction). */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionStatus status = TransactionStatus.PENDING;

    @Column(nullable = false)
    private Instant paymentDate = Instant.now();

    /** Historique des transactions PSP liées à ce paiement */
    @OneToMany(mappedBy = "payment", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Transaction> transactions = new ArrayList<>();
}
