package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final int id;
    private List<Product> productList;
    private double total;

    public Order(int id){
        this.id = id;
        this.productList = new ArrayList<>();
        this.total = 0.0;
    }

    public int getId() {
        return id;
    }

//    public void setId(int id) {
//        this.id = id;
//    }

    public List<Product> getProductList() {
        return productList;
    }

    public void setProductList(List<Product> productList) {
        this.productList = productList;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
