package com.blogapp.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("http://localhost:5173")
public class AHello {
	
	@GetMapping("/")
	public String getHelloo() {
		return "Hello world!!!";
	}
}
