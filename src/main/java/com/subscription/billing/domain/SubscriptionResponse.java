package com.subscription.billing.domain;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class SubscriptionResponse {
    private Long id;
    private Long customerId;
    private Long planId;
    private LocalDate startDate;
    private LocalDate nextBillingDate;
    private BigDecimal monthlyPriceSnapshot;
    private Integer freeLimitSnapshot;
    private BigDecimal pricePerUnitSnapshot;
    private String status;
    public SubscriptionResponse(Long id, Long customerId, Long planId,
                                LocalDate startDate, LocalDate nextBillingDate,
                                BigDecimal monthlyPriceSnapshot,
                                Integer freeLimitSnapshot,
                                BigDecimal pricePerUnitSnapshot,
                                String status){
        this.id = id;
        this.customerId = customerId;
        this.planId = planId;
        this.startDate = startDate;
        this.nextBillingDate = nextBillingDate;
        this.monthlyPriceSnapshot = monthlyPriceSnapshot;
        this.freeLimitSnapshot = freeLimitSnapshot;
        this.pricePerUnitSnapshot = pricePerUnitSnapshot;
        this.status = status;
    }
}
