package com.example.User_Service.controller;

import com.example.User_Service.entity.User;
import com.example.User_Service.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @Autowired
    private UserRepo userRepo;

    @PostMapping
    public User save(@RequestBody User user) {
        return userRepo.save(user);
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userRepo.findById(id).orElseThrow();
    }
}
