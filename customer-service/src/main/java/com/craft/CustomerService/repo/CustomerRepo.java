package com.craft.CustomerService.repo;

import java.util.List;
import com.craft.CustomerService.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepo extends JpaRepository<Customer, Long> {
    List<Customer> findByEmail(String email);
}
