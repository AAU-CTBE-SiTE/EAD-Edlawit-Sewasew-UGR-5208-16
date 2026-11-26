package com.example.orderservice.dto;

public class OrderRequestDto {
    private String customerId;
    private String productName;
    private Integer quantity;
    private Double price;

    public OrderRequestDto() {
    }

    public OrderRequestDto(String customerId, String productName, Integer quantity, Double price) {
        this.customerId = customerId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
