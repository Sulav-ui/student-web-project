package com.shiva.repo;

import com.shiva.dto.UserRequest;
import com.shiva.dto.UserResponse;

public interface UserService {
UserResponse createUser(UserRequest request);
}
