package com.emsi.paymentservice.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "rate")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Rate {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(nullable = false)
    private String zoneCode;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal hourlyRate;

    private LocalDate validFrom;
    private LocalDate validTo;
}
