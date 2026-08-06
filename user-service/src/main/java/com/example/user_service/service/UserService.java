package com.example.user_service.service;

import com.example.user_service.dto.AuthResponse;
import com.example.user_service.dto.LoginRequest;
import com.example.user_service.dto.RegisterRequest;
import com.example.user_service.dto.UserResponse;

public interface UserService {
    AuthResponse register(RegisterRequest request);
    AuthResponse sendOtp(String mobile);
    AuthResponse login(LoginRequest request);
    AuthResponse adminLogin(LoginRequest request);
    UserResponse getUserById(Long id);
}
