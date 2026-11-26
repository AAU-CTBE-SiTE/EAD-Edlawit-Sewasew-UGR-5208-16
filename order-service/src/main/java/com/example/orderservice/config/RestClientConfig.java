package com.example.orderservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("${customer.service.url:http://localhost:8080}")
    private String customerServiceUrl;

    @Bean
    public RestClient customerRestClient() {
        return RestClient.builder()
                .baseUrl(customerServiceUrl)
                .build();
    }
}
