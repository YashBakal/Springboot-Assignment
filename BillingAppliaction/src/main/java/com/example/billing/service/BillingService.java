package com.example.billing.service;

import org.springframework.stereotype.Component;

@Component
public class BillingService {
    private int total = 0;

    public void add(int amount) {
        this.total += amount;
    }

    public int getTotal() {
        return total;
    }
}
