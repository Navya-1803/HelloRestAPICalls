package com.example.hellorestapicalls.controller;


import com.example.hellorestapicalls.entity.RestAPI;
import com.example.hellorestapicalls.service.RestAPIService;
import org.springframework.web.bind.annotation.*;

@RestController
public class RestAPIController {

    @PostMapping("/hello/post")
    public String saveMessageToRestAPI(@RequestBody RestAPI restAPI){
        return "Hello " + restAPI.getFirstName() + " " + restAPI.getLastName() + " from BridgeLabz";
    }

}
