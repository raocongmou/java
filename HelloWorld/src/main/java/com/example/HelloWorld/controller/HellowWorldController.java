package com.example.HelloWorld.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HellowWorldController {
    @RequestMapping("/hello")
    public String hello() {
        return "hello world!";
    }
}
