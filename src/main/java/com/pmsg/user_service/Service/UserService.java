package com.pmsg.user_service.Service;

import java.net.PasswordAuthentication;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.pmsg.user_service.repository.UserRepository;
import com.pmsg.user_service.config.PasswordConfig;
import com.pmsg.user_service.dto.UserRequest;
import com.pmsg.user_service.dto.UserResponse;
import com.pmsg.user_service.entity.User;
@Service 
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public UserResponse registerUser(UserRequest request){
      //return  userRepository.save(user);

      //1. Convert incoming user request into a user Entity
      User user = new User(
        request.getName(),
        request.getDob(), 
        request.getEmail(),
        passwordEncoder.encode(request.getPassword()),
        request.getMobile());



        //2. Save the user with encoded password
        User savedUser = userRepository.save(user);

        //3. Convert the saved entity to response DTO
        return new UserResponse(
            savedUser.getId(),
            savedUser.getName(),
            savedUser.getDob(),
            savedUser.getEmail(),
            savedUser.getMobile());
    }

    
}