package com.shiva.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shiva.dto.UserRequest;
import com.shiva.dto.UserResponse;
import com.shiva.entity.User;
import com.shiva.entity.UserProfile;
import com.shiva.repo.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Transactional
    @Override
    public UserResponse createUser(UserRequest request) {

        // Create User object
        User user = new User();

        user.setUserName(request.getUserName());
        user.setPassword(request.getPassword());

        // Create UserProfile object
        UserProfile profile = new UserProfile();

        profile.setEmail(request.getEmail());
        profile.setMobile(request.getMobile());
        profile.setAddress(request.getAddress());

        // Establish bidirectional relationship
        user.setProfile(profile);
        profile.setUser(user);

        // Save User and UserProfile using cascade
        User saveUser = userRepository.save(user);

        // Prepare response DTO
        UserResponse response = new UserResponse();

        response.setUserId(saveUser.getUserId());
        response.setUserName(saveUser.getUserName());

        response.setPid(saveUser.getProfile().getPid());
        response.setEmail(saveUser.getProfile().getEmail());
        response.setMobile(saveUser.getProfile().getMobile());
        response.setAddress(saveUser.getProfile().getAddress());

        return response;
    }
}