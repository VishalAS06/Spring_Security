package com.example.springsecurity.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
@RequestMapping("/user")
public class UserController {

    @GetMapping("/greet")
    public String greet() {
        return "Hii This is user";
    }
    

}
