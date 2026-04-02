package com.subscription.billing.repository;

import com.subscription.billing.entity.Subscription;
import com.subscription.billing.entity.Usage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface UsageRepository extends JpaRepository<Usage, Long> {
}
