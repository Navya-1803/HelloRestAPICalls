package com.example.hellorestapicalls.controller;


import org.springframework.web.bind.annotation.*;

@RestController
public class RestAPIController {

    @GetMapping("/hello/query")
    public String sayHello(@RequestParam String name) {
        return  "Hello " + name;
    }
}
