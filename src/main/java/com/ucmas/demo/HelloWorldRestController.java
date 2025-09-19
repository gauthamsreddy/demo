package com.ucmas.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class HelloWorldRestController {
   // private final RestTemplate restTemplate;
   // @Autowired
   // public HelloWorldRestController(RestTemplate restTemplate) {
     //   this.restTemplate = restTemplate;
    //}
    private final HelloWorldRestService helloWorldRestService;

    public HelloWorldRestController(HelloWorldRestService helloWorldRestService) {
        this.helloWorldRestService = helloWorldRestService;
    }

    @GetMapping("/sayHello")
    public String sayHello() {
        return "Hello World!";
    }
    @GetMapping("/callexternal")
    public String callService() {
      //  String URL = "http://localhost:8081/sayHello2";
      // return restTemplate.getForObject(URL, String.class);
        return helloWorldRestService.getMessage();
    }
}
