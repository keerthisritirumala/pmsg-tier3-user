package com.pmsg.user_service.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pmsg.user_service.Service.UserService;
import com.pmsg.user_service.entity.User;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.pmsg.user_service.dto.UserRequest;
import com.pmsg.user_service.dto.UserResponse;


@RestController 
@RequestMapping ("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }


@PostMapping("/registerUser")
public UserResponse registerUser(@RequestBody UserRequest request){
    UserResponse result = userService.registerUser(request);
    return result;
}   
}
