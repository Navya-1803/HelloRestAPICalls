package com.example.hellorestapicalls.controller;


import org.springframework.web.bind.annotation.*;

@RestController
public class RestAPIController {

    @GetMapping("/hello/{name}")
    public String sayHello(@PathVariable String name) {
        return  "Hello " + name;
    }
}
