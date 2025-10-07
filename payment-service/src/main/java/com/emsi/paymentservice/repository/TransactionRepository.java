package com.emsi.paymentservice.repository;

import com.emsi.paymentservice.domain.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, java.util.UUID> {}