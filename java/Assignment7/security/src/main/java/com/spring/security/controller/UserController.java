package com.spring.security.controller;

import com.spring.security.model.Users;
import com.spring.security.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
//UserController
@RestController
public class UserController {

    @Autowired
    private UserService service;

//    private List<Users> users = new ArrayList<>(List.of(
//            new Users(101,"Tanvi","tan@123"),
//            new Users(102,"Resham","resh@123")
//    ));

    @GetMapping("/users")
    public List<Users> user(){
        return user();
    }

    @PostMapping("/register")
    public Users register(@RequestBody Users user){
        return service.register(user);
    }

//@RequestMapping("/")
//public String greet(){
//    return "Hello guys welcome to my channel!!";
}


