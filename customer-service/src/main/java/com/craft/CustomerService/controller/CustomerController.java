package com.craft.CustomerService.controller;

import java.util.List;
import com.craft.CustomerService.entity.Customer;
import com.craft.CustomerService.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService service;

    public CustomerController(CustomerService service) { this.service = service; }

    @GetMapping("/allcustomers")
    public List<Customer> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        return ResponseEntity.of(service.getById(id));
    }

    @GetMapping("/email/{value}")
    public List<Customer> getByEmail(@PathVariable String value) { return service.getByEmail(value); }

    @PostMapping
    public Customer create(@RequestBody Customer item) { return service.save(item); }

    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id, @RequestBody Customer item) {
        item.setId(id);
        return service.save(item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
