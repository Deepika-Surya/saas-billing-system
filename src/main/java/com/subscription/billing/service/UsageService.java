package com.subscription.billing.service;

import com.subscription.billing.domain.CreateUsageRequest;
import com.subscription.billing.domain.UsageResponse;
import com.subscription.billing.entity.Subscription;
import com.subscription.billing.entity.Usage;
import com.subscription.billing.repository.SubscriptionRepository;
import com.subscription.billing.repository.UsageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class UsageService {
    private SubscriptionRepository subscriptionRepository;
    private UsageRepository usageRepository;

    public UsageService(SubscriptionRepository subscriptionRepository,
                        UsageRepository usageRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.usageRepository = usageRepository;
    }

    public UsageResponse createUsage(CreateUsageRequest request) {
        Subscription subscription  = subscriptionRepository.findById(request.getSubscriptionId())
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        Usage usage = new Usage();
        usage.setSubscription(subscription);
        usage.setUnitsUsed(request.getUnitsUsed());
        usage.setUsageDate(LocalDate.now());

        Usage saved = usageRepository.save(usage);

        UsageResponse usageResponse = new UsageResponse(
                saved.getId(), saved.getSubscription().getId(), saved.getUnitsUsed(), saved.getUsageDate()
        );

        return usageResponse;
    }
}
