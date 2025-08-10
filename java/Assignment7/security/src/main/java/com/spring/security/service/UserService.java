package com.spring.security.service;

import com.spring.security.controller.UserController;
import com.spring.security.model.Users;
import com.spring.security.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
//UserService
@Service
public class UserService {

    @Autowired
    private UserRepo repo;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public Users register(Users user){
        user.setPassword(encoder.encode(user.getPassword()));
    return repo.save(user);
    }

    public boolean authenticate(String username, String password) {
        return false;
    }
}
