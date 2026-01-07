package com.example.springsecurity.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class GeneralController {
	
	@GetMapping("/greet")
	public String greet() {
		return "Wellcome to Spring Security";
	}

}
