package org.example.service;

import org.example.model.Order;

public interface PricingPolicy {
    double calculateTotal(Order order);
}
