package com.emsi.paymentservice.repository;

import com.emsi.paymentservice.domain.entity.Receipt;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReceiptRepository extends JpaRepository<Receipt, java.util.UUID> {}