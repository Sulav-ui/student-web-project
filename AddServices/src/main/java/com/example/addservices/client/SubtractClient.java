package com.example.addservices.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "SubtractService")
public interface SubtractClient {
	@GetMapping("/subtract")
    public int subtract(@RequestParam("a") int a, @RequestParam("b") int b);

}
