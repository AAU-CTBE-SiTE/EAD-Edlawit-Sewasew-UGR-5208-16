package com.craft.OrderService.repo;

import java.util.List;
import com.craft.OrderService.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Orders, Long> {
    List<Orders> findByCustomerId(String customerId);
}
