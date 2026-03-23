package com.bankapp.bankcode.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bankapp.bankcode.dto.LoginRequest;
import com.bankapp.bankcode.dto.RegisterRequest;
import com.bankapp.bankcode.entity.User;
import com.bankapp.bankcode.service.UserService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@Valid @RequestBody RegisterRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        return service.register(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request) {
        return service.login(request.getEmail(), request.getPassword());
    }
}