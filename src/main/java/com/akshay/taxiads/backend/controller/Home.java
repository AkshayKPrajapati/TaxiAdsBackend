package com.akshay.taxiads.backend.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class Home {
	@GetMapping("/")
	public String getMethodName() {
		return new String("Application is running");
	}
	
}
