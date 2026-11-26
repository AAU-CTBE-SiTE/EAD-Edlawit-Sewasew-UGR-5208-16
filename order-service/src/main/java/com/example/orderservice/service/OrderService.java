package com.example.orderservice.service;

import com.example.orderservice.client.CustomerClient;
import com.example.orderservice.dto.CustomerDto;
import com.example.orderservice.dto.OrderRequestDto;
import com.example.orderservice.dto.OrderResponseDto;
import com.example.orderservice.exception.DuplicateOrderException;
import com.example.orderservice.exception.ResourceNotFoundException;
import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository orderRepository;
    private final CustomerClient customerClient;

    public OrderService(OrderRepository orderRepository, CustomerClient customerClient) {
        this.orderRepository = orderRepository;
        this.customerClient = customerClient;
    }

    public OrderResponseDto createOrder(OrderRequestDto request) {
        // Enforce 1-to-1 setup: one order per customer
        if (orderRepository.existsByCustomerId(request.getCustomerId())) {
            throw new DuplicateOrderException("An order already exists for customer ID: " + request.getCustomerId());
        }

        // Verify customer exists in Customer Service via RestClient
        CustomerDto customer = customerClient.getCustomerById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found in Customer Service with ID: " + request.getCustomerId()));

        Order order = new Order();
        order.setCustomerId(request.getCustomerId());
        order.setProductName(request.getProductName());
        order.setQuantity(request.getQuantity());
        order.setPrice(request.getPrice());
        order.setOrderDate(LocalDateTime.now());

        Order savedOrder = orderRepository.save(order);
        return mapToResponseDto(savedOrder, customer);
    }

    public List<OrderResponseDto> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::enrichOrderWithCustomer)
                .toList();
    }

    public OrderResponseDto getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order with ID " + id + " not found"));
        return enrichOrderWithCustomer(order);
    }

    public OrderResponseDto getOrderByCustomerId(String customerId) {
        Order order = orderRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("No order found for customer ID: " + customerId));
        return enrichOrderWithCustomer(order);
    }

    public void deleteOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order with ID " + id + " not found"));
        orderRepository.delete(order);
    }

    private OrderResponseDto enrichOrderWithCustomer(Order order) {
        CustomerDto customer = customerClient.getCustomerById(order.getCustomerId()).orElse(null);
        return mapToResponseDto(order, customer);
    }

    private OrderResponseDto mapToResponseDto(Order order, CustomerDto customer) {
        return new OrderResponseDto(
                order.getId(),
                order.getCustomerId(),
                order.getProductName(),
                order.getQuantity(),
                order.getPrice(),
                order.getOrderDate(),
                customer
        );
    }
}
