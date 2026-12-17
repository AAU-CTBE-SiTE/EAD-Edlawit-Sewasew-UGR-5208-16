package com.craft.OrderService.service;

import java.util.List;
import java.util.Optional;
import com.craft.OrderService.entity.Orders;
import com.craft.OrderService.repo.OrderRepo;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderRepo repo;

    public OrderService(OrderRepo repo) { this.repo = repo; }

    public List<Orders> getAll() { return repo.findAll(); }
    public Optional<Orders> getById(Long id) { return repo.findById(id); }
    public List<Orders> getByCustomerId(String value) { return repo.findByCustomerId(value); }
    public Orders save(Orders item) { return repo.save(item); }
    public void delete(Long id) { repo.deleteById(id); }
}
