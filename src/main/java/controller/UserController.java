package com.mannan.medicine_reminder.controller;

import com.mannan.medicine_reminder.entity.User;
import com.mannan.medicine_reminder.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.mannan.medicine_reminder.dto.LoginRequest;
import java.util.Optional;
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(
            @RequestBody User user){

        return service.register(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request){

        Optional<User> userOpt =
                service.findByEmail(request.getEmail());

        if(userOpt.isPresent()){

            User user = userOpt.get();

            if(user.getPassword()
                    .equals(request.getPassword())){

                return user;
            }
        }

        throw new RuntimeException(
                "Invalid Email or Password");
    }
}

