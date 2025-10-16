package com.klef.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class employeecontroller {
	@GetMapping("/")
	public String home() {
		return "wow";
	}
	
	@GetMapping("/demo")
	public String demo() {
		return "demo";
	}
	
}
