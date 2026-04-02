package com.subscription.billing.domain;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CreatePlanRequest {

    private String name;
    private BigDecimal monthlyPrice;
    private Integer freeLimit;
    private BigDecimal pricePerUnit;

}
