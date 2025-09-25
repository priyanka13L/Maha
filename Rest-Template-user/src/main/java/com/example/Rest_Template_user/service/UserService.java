package com.example.Rest_Template_user.service;

import com.example.Rest_Template_user.entity.User;
import com.example.Rest_Template_user.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;


    public User addUser(User user){
        return userRepo.save(user);
    }


    public User getUserById(Long id){
        return userRepo.findById(id).orElseThrow(()->new RuntimeException("User not found"));
    }
}
