package com.ucmas.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * This is the configuration for Rest Service or DB or kafka..
 */
@Configuration
public class WebClientConfig {
    @Bean
    public RestTemplate restTemplate() {
     return new RestTemplate();
    }
}
