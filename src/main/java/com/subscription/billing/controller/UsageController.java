package com.subscription.billing.controller;

import com.subscription.billing.domain.CreateUsageRequest;
import com.subscription.billing.domain.UsageResponse;
import com.subscription.billing.service.UsageService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usage")
public class UsageController {

    private final UsageService usageService;
    public UsageController(UsageService usageService) {
        this.usageService = usageService;
    }

    public UsageResponse createUsage(@RequestBody CreateUsageRequest request) {
        UsageResponse response = usageService.createUsage(request);
        return response;
    }
}
