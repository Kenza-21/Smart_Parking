package com.emsi.paymentservice.mapper;

import com.emsi.paymentservice.domain.dto.RateResponse;
import com.emsi.paymentservice.domain.entity.Rate;

public final class RateMapper {
    private RateMapper(){}
    public static RateResponse toDto(Rate r){
        return new RateResponse(r.getId(), r.getZoneCode(), r.getHourlyRate(), r.getValidFrom(), r.getValidTo());
    }
}