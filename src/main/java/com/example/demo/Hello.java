package com.example.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
	
	//localhost:8080
	
	@RequestMapping("/")
	public String greet() {
		return "Hello World GG";
	}

}
