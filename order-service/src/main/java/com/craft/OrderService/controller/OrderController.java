package com.craft.OrderService.controller;

import java.util.List;
import com.craft.OrderService.entity.Orders;
import com.craft.OrderService.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) { this.service = service; }

    @GetMapping("/allorders")
    public List<Orders> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Orders> getById(@PathVariable Long id) {
        return ResponseEntity.of(service.getById(id));
    }

    @GetMapping("/customer/{value}")
    public List<Orders> getByCustomerId(@PathVariable String value) { return service.getByCustomerId(value); }

    @PostMapping
    public Orders create(@RequestBody Orders item) { return service.save(item); }

    @PutMapping("/{id}")
    public Orders update(@PathVariable Long id, @RequestBody Orders item) {
        item.setId(id);
        return service.save(item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
