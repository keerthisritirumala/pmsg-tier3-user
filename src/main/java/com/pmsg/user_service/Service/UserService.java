package com.pmsg.user_service.Service;

import org.springframework.stereotype.Service;


import com.pmsg.user_service.Repository.UserRepository;
import com.pmsg.user_service.Entity.User;

@Service 
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User registerUser(User user){
      return  userRepository.save(user);

    }
}