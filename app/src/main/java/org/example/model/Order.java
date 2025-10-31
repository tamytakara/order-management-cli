package org.example.model;

import org.example.service.CalculatePricingService;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final int id;
    private List<OrderItem> itemList;
    private OrderStatus status;

    public Order(int id){
        this.id = id;
        this.itemList = new ArrayList<>();
        this.status = OrderStatus.CREATED;
    }

    public int getId() {
        return id;
    }

    public List<OrderItem> getItemList() {
        return itemList;
    }

    public void setProductList(List<OrderItem> itemList) {
        this.itemList = itemList;
    }

    public double getTotal() {
        CalculatePricingService calculatePricingService = new CalculatePricingService();
        return calculatePricingService.calculateTotal(this);
    }

    public OrderStatus getStatus(){
        return this.status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
