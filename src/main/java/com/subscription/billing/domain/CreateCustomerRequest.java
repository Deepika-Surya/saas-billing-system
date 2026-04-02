package com.subscription.billing.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCustomerRequest {
    private String name;
    private String email;
}
