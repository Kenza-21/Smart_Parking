package com.emsi.paymentservice.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "receipt")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Receipt {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "uuid")
    private UUID id;

    /** Transaction à laquelle appartient ce reçu */
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "transaction_id", nullable = false)
    private Transaction transaction;

    /** Numéro de reçu lisible par l’utilisateur (généré côté service) */
    @Column(nullable = false, length = 64, unique = true)
    private String reference;

    @Column(nullable = false)
    private Instant issuedAt = Instant.now();
}
