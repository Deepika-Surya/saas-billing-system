package com.subscription.billing.domain;

import com.subscription.billing.entity.Subscription;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateUsageRequest {
    private Long subscriptionId;
    private Long unitsUsed;
}
