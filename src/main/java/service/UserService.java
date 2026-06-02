package com.mannan.medicine_reminder.service;

import com.mannan.medicine_reminder.entity.User;
import com.mannan.medicine_reminder.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public User register(User user){
        return repository.save(user);
    }

    public Optional<User> findByEmail(String email){
        return repository.findByEmail(email);
    }
}