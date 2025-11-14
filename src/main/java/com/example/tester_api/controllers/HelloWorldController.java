package com.example.tester_api.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.example.tester_api.model.Hello;
import com.example.tester_api.model.HelloRequest;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class HelloWorldController {
    @PostMapping("/hello")
    public Hello hello(@RequestBody HelloRequest requestHello) {
        return new Hello(requestHello.getInput());
    }
}
