package com.example.hellorestapicalls.controller;


import org.springframework.web.bind.annotation.*;

@RestController
public class RestAPIController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from BridgeLabz";
    }
}
