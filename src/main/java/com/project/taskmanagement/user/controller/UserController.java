package com.project.taskmanagement.user.controller;

import com.project.taskmanagement.user.dto.UserLoginRequestDTO;
import com.project.taskmanagement.user.dto.UserRegisterRequestDTO;
import com.project.taskmanagement.user.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService service){
        this.userService = service;
    }


    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> registerUser(@RequestBody UserRegisterRequestDTO requestDTO){
        return userService.registerUser(requestDTO);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody UserLoginRequestDTO requestDTO){
        return userService.login(requestDTO);
    }


}
