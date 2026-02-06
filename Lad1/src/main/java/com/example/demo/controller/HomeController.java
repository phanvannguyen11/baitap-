package com.example.demo.controller;


import com.example.demo.service.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @Autowired
    private GreetingService greetingService;

    @GetMapping("/")
    public String home() {
        return greetingService.greet();
    }
}
