package org.example.service;

import org.example.model.Order;
import org.example.model.OrderItem;

import java.util.ArrayList;

public class CalculatePricingService implements PricingPolicy {
    public CalculatePricingService(){
    }

    public double calculateTotal(Order order){
        double total = 0.0;
        ArrayList<OrderItem> items = (ArrayList<OrderItem>) order.getItemList();

        for (OrderItem item : items) {
            total += item.calculateSubtotal();
        }

        return total;
    }
}
