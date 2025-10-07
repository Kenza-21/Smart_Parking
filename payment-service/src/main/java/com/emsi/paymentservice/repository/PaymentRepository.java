package com.emsi.paymentservice.repository;

import com.emsi.paymentservice.domain.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, java.util.UUID> {}