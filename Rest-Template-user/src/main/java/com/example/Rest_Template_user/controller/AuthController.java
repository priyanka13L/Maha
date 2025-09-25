package com.example.Rest_Template_user.controller;


import com.example.Rest_Template_user.entity.User;
import com.example.Rest_Template_user.repository.UserRepo;
import com.example.Rest_Template_user.security.JwtUtil;
import com.example.Rest_Template_user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private  JwtUtil jwtUtil;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserService userService;

     @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user){

        if(userRepo.findByName(user.getName()).isPresent()){
            return ResponseEntity.badRequest().body("Username already taken");
        }

        User newUser=new User();
        newUser.setName(user.getName());


        String encodedPassword = passwordEncoder.encode(user.getPassword());
        newUser.setPassword(encodedPassword);

        User savedUser=userRepo.save(newUser);
        return new ResponseEntity<>("user registerd successfully", HttpStatus.OK);


    }

    @PostMapping("/login")
    public String login(@RequestBody User user){
        Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getName(),user.getPassword()));
        if(authentication.isAuthenticated()){
            return jwtUtil.generateToken(user.getName());
        }
        throw new RuntimeException("Invalid Login");
    }


    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById( @RequestHeader("X-Authenticated-User") @RequestParam Long id ){
        User user1=userService.getUserById(id);
        return new ResponseEntity<>(user1,HttpStatus.OK);
    }
}
