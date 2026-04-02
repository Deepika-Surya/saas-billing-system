package com.subscription.billing.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "plans")
@Getter
@Setter
public class Plan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private BigDecimal monthlyPrice;
    private Integer freeLimit;
    private BigDecimal pricePerUnit;

    public Plan(){};

    public Plan(String name, BigDecimal monthlyPrice, Integer freeLimit, BigDecimal pricePerUnit) {
        this.name = name;
        this.monthlyPrice = monthlyPrice;
        this.freeLimit = freeLimit;
        this.pricePerUnit = pricePerUnit;
    }

}
