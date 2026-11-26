package com.example.orderservice.client;

import com.example.orderservice.dto.CustomerDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.Optional;

@Service
public class CustomerClient {

    private static final Logger log = LoggerFactory.getLogger(CustomerClient.class);
    private final RestClient restClient;

    public CustomerClient(RestClient customerRestClient) {
        this.restClient = customerRestClient;
    }

    public Optional<CustomerDto> getCustomerById(String customerId) {
        try {
            log.info("Calling Customer Service via RestClient for customerId: {}", customerId);
            CustomerDto customer = restClient.get()
                    .uri("/customers/{id}", customerId)
                    .retrieve()
                    .body(CustomerDto.class);
            return Optional.ofNullable(customer);
        } catch (HttpClientErrorException.NotFound e) {
            log.warn("Customer with ID {} not found in Customer Service", customerId);
            return Optional.empty();
        } catch (Exception e) {
            log.error("Error communicating with Customer Service: {}", e.getMessage());
            throw new RuntimeException("Failed to retrieve customer from Customer Service: " + e.getMessage(), e);
        }
    }
}
