package com.craft.OrderService.entity;

import lombok.Data;
import jakarta.persistence.*;

@Data
@Entity
@Table(name = "orders")
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customerId;
    private String product;
    private Double amount;
}
