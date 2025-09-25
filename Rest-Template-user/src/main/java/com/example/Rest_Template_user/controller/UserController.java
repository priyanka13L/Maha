package com.example.Rest_Template_user.controller;

import com.example.Rest_Template_user.entity.User;
import com.example.Rest_Template_user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
 private UserService userService;

    @PostMapping()
 public ResponseEntity<User> createUser(@RequestBody User user)   {
 User user1=userService.addUser(user);
 return new ResponseEntity<>(user1, HttpStatus.OK);
 }

 @GetMapping("/{id}")
 public ResponseEntity<User> getUserById(@RequestParam Long id){
     User user1=userService.getUserById(id);
     return new ResponseEntity<>(user1,HttpStatus.OK);
 }

}
