package com.subscription.billing.domain;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UsageResponse {
    private Long id;
    private Long subscriptionId;
    private Long unitsUsed;
    private LocalDate usageDate;

    public UsageResponse(Long id, Long subscriptionId, Long unitsUsed, LocalDate usageDate) {
        this.id = id;
        this.subscriptionId = subscriptionId;
        this.unitsUsed = unitsUsed;
        this.usageDate = usageDate;
    }
}
