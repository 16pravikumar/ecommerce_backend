package com.ecommerce.dto;

import java.time.LocalDateTime;

public class OrderResponse {
    private Long customerId;
    private String customerName;
    private Double totalAmount;
    private String itemName;
    private LocalDateTime orderTime;

    public OrderResponse(Long customerId, String customerName, Double totalAmount, String itemName, LocalDateTime orderTime) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.totalAmount = totalAmount;
        this.itemName = itemName;
        this.orderTime = orderTime;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public String getItemName() {
        return itemName;
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }
}
