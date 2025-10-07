package com.emsi.paymentservice.repository;

import com.emsi.paymentservice.domain.entity.Rate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface RateRepository extends JpaRepository<Rate, java.util.UUID> {
    List<Rate> findByZoneCodeOrderByValidFromDesc(String zoneCode);
    Optional<Rate> findTop1ByZoneCodeOrderByValidFromDesc(String zoneCode);
}