package com.bankapp.bankcode.service;

import com.bankapp.bankcode.entity.User;

public interface UserService {
	
    User register(User user);
    User login(String email, String password);
    
    
}