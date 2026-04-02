package com.subscription.billing.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "usages")
@Getter
@Setter
public class Usage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "subscription_id", nullable = false)
    private Subscription subscription;

    private Long unitsUsed;

    private LocalDate usageDate;

    public Usage() {}
    public Usage(Subscription subscription, Long unitsUsed, LocalDate usageDate) {
        this.subscription = subscription;
        this.unitsUsed = unitsUsed;
        this.usageDate = usageDate;
    }
}
