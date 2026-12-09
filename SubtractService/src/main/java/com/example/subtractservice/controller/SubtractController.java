package com.example.subtractservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SubtractController {
	@GetMapping("/subtract")
	public int subtract(@RequestParam("a") int a, @RequestParam("b") int b) {
		
		return a-b;
		
	}
	

}
