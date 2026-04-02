package com.subscription.billing.service;

import com.subscription.billing.domain.CreateSubscriptionRequest;
import com.subscription.billing.domain.SubscriptionResponse;
import com.subscription.billing.entity.Customer;
import com.subscription.billing.entity.Plan;
import com.subscription.billing.entity.Subscription;
import com.subscription.billing.entity.SubscriptionStatus;
import com.subscription.billing.repository.CustomerRepository;
import com.subscription.billing.repository.PlanRepository;
import com.subscription.billing.repository.SubscriptionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class SubscriptionService {
    private final SubscriptionRepository subscriptionRepository;
    private final PlanRepository planRepository;
    private final CustomerRepository customerRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository,
                               PlanRepository planRepository, CustomerRepository customerRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.planRepository = planRepository;
        this.customerRepository = customerRepository;
    }

    public SubscriptionResponse createSubscription(CreateSubscriptionRequest request) {
        Plan plan = planRepository.findById(request.getPlanId())
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        LocalDate startDate = LocalDate.now();
        LocalDate nextBillingDate = startDate.plusMonths(1);

        Subscription subscription = new Subscription(
                plan,
                customer,
                startDate,
                nextBillingDate,
                plan.getMonthlyPrice(),
                plan.getFreeLimit(),
                plan.getPricePerUnit(),
                SubscriptionStatus.ACTIVE
        );

        Subscription saved = subscriptionRepository.save(subscription);

        SubscriptionResponse response =  new SubscriptionResponse(
                saved.getId(),
                saved.getCustomer().getId(),
                saved.getPlan().getId(),
                saved.getStartDate(),
                saved.getNextBillingDate(),
                saved.getMonthlyPriceSnapshot(),
                saved.getFreeLimitSnapshot(),
                saved.getPricePerUnitSnapshot(),
                saved.getStatus().name()
        );

        return response;
    }
}
