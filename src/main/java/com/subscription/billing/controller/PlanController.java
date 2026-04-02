package com.subscription.billing.controller;

import com.subscription.billing.domain.CreatePlanRequest;
import com.subscription.billing.domain.PlanResponse;
import com.subscription.billing.service.PlanService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/plans")
public class PlanController {
    private final PlanService planService;
    public PlanController(PlanService planService){
        this.planService = planService;
    }

    @PostMapping
    public PlanResponse createPlan(@RequestBody CreatePlanRequest createPlanRequest){
        return planService.createPlan(createPlanRequest);
    }
}
