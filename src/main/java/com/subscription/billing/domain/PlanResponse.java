package com.subscription.billing.domain;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class PlanResponse {
    private Long id;
    private String name;
    private BigDecimal monthlyPrice;
    private Integer freeLimit;
    private BigDecimal pricePerUnit;
    public PlanResponse(Long id, String name, BigDecimal monthlyPrice, Integer freeLimit, BigDecimal pricePerUnit) {
        this.id = id;
        this.name = name;
        this.monthlyPrice = monthlyPrice;
        this.freeLimit = freeLimit;
        this.pricePerUnit = pricePerUnit;
    }

}
