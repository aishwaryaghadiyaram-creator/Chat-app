package com.snist.chatapp.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.snist.chatapp.model.User;
import com.snist.chatapp.repository.UserRepository;

@RestController
@CrossOrigin(origins = "http://localhost:5173")   // ⭐ important
public class AuthController {

    @Autowired
    private UserRepository repo;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        user.setPassword(encoder.encode(user.getPassword()));
        repo.save(user);

        return "Registered Successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        Optional<User> dbUser = repo.findByUsername(user.getUsername());

        if (dbUser.isPresent()) {
            boolean ok = encoder.matches(user.getPassword(), dbUser.get().getPassword());

            if (ok) {
                return "Login Success";
            }
        }

        return "Invalid Login";
    }
}