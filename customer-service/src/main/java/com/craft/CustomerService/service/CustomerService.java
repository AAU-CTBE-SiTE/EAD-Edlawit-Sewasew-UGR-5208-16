package com.craft.CustomerService.service;

import java.util.List;
import java.util.Optional;
import com.craft.CustomerService.entity.Customer;
import com.craft.CustomerService.repo.CustomerRepo;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    private final CustomerRepo repo;

    public CustomerService(CustomerRepo repo) { this.repo = repo; }

    public List<Customer> getAll() { return repo.findAll(); }
    public Optional<Customer> getById(Long id) { return repo.findById(id); }
    public List<Customer> getByEmail(String value) { return repo.findByEmail(value); }
    public Customer save(Customer item) { return repo.save(item); }
    public void delete(Long id) { repo.deleteById(id); }
}
