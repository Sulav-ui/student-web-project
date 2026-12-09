package com.example.addservices.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.addservices.client.SubtractClient;

@RestController
public class AddController {
	@Autowired
    private SubtractClient subtractClient;
	
	@GetMapping("/add")
    public int add(@RequestParam("a") int a,
                   @RequestParam("b") int b) {

        return a + b;
    }

    @GetMapping("/call-subtract")
    public int callSubtract(@RequestParam("a") int a,
                            @RequestParam("b") int b) {

        return subtractClient.subtract(a, b);
    	
    }
}
