package com.subscription.billing.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "Subscriptions")
@Getter
@Setter
public class Subscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "plan_id", nullable = false)
    private Plan plan;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    private LocalDate startDate;

    private LocalDate nextBillingDate;

    private BigDecimal monthlyPriceSnapshot;

    private Integer freeLimitSnapshot;

    private BigDecimal pricePerUnitSnapshot;

    @Enumerated(EnumType.STRING)
    private SubscriptionStatus status;

    public Subscription() {}

    public Subscription(Plan plan,
                        Customer customer,
                        LocalDate startDate,
                        LocalDate nextBillingDate,
                        BigDecimal monthlyPriceSnapshot,
                        Integer freeLimitSnapshot,
                        BigDecimal pricePerUnitSnapshot,
                        SubscriptionStatus status) {
        this.plan = plan;
        this.customer = customer;
        this.startDate = startDate;
        this.nextBillingDate = nextBillingDate;
        this.monthlyPriceSnapshot = monthlyPriceSnapshot;
        this.freeLimitSnapshot = freeLimitSnapshot;
        this.pricePerUnitSnapshot = pricePerUnitSnapshot;
        this.status = status;
    }
}
