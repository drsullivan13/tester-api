package com.example.tester_api.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.example.tester_api.model.Hello;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HelloWorldController {
    @GetMapping("/hello")
    public Hello hello() {
        return new Hello("Hello, World!");
    }
}
