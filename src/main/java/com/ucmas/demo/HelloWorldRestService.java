package com.ucmas.demo;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class HelloWorldRestService {
    private final RestTemplate restTemplate;

    public HelloWorldRestService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String getMessage() {
        String URL = "http://localhost:8081/sayHello2";
        return restTemplate.getForObject(URL, String.class);
    }
}
