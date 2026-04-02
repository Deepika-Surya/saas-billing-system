package com.subscription.billing.controller;

import com.subscription.billing.domain.CreateSubscriptionRequest;
import com.subscription.billing.domain.SubscriptionResponse;
import com.subscription.billing.service.SubscriptionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/subscription")
public class SubscriptionController {
    private final SubscriptionService subscriptionService;
    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping
    public SubscriptionResponse createSubscription(@RequestBody CreateSubscriptionRequest request) {
        return subscriptionService.createSubscription(request);
    }
}
