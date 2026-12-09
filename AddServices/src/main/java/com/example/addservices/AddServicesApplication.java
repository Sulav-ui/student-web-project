package com.example.addservices;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AddServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(AddServicesApplication.class, args);
	}

}
