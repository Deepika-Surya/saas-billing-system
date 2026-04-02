package com.subscription.billing.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateSubscriptionRequest {
    private Long customerId;
    private Long planId;
}
