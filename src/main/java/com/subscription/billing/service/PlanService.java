package com.subscription.billing.service;

import com.subscription.billing.domain.CreatePlanRequest;
import com.subscription.billing.domain.PlanResponse;
import com.subscription.billing.entity.Plan;
import com.subscription.billing.repository.PlanRepository;
import org.springframework.stereotype.Service;

@Service
public class PlanService {
    private final PlanRepository planRepository;

    public PlanService(PlanRepository planRepository){
        this.planRepository = planRepository;
    }

    public PlanResponse createPlan(CreatePlanRequest createPlanRequest){
        Plan plan = new Plan(
                createPlanRequest.getName(),
                createPlanRequest.getMonthlyPrice(),
                createPlanRequest.getFreeLimit(),
                createPlanRequest.getPricePerUnit()
        );
        Plan savePlan = planRepository.save(plan);
        PlanResponse response = new PlanResponse(
                savePlan.getId(),
                savePlan.getName(),
                savePlan.getMonthlyPrice(),
                savePlan.getFreeLimit(),
                savePlan.getPricePerUnit()
        );
        return response;
    }
}

