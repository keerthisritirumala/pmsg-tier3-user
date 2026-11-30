package com.pmsg.user_service.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pmsg.user_service.Service.UserService;
import com.pmsg.user_service.entity.User;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController 
@RequestMapping ("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }


@PostMapping("/registerUser")
public User registerUser(@RequestBody User user){
    User result = userService.registerUser(user);
    return result;
}   
}
