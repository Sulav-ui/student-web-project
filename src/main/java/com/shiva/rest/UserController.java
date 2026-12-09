package com.shiva.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.shiva.dto.UserRequest;
import com.shiva.dto.UserResponse;
import com.shiva.repo.UserServiceImpl;

@RestController
public class UserController {

	@Autowired
	private UserServiceImpl userService;
	
	@PostMapping("/insert")
	public UserResponse register(@RequestBody  UserRequest request)
	{
		UserResponse response = userService.createUser(request);
		
		return response;
	}
}
