package com.example.demo.service;

import com.example.demo.model.dto.request.LoginRequest;
import com.example.demo.model.dto.request.RegisterRequest;
import com.example.demo.model.dto.request.UserUpdateRequest;
import com.example.demo.model.dto.response.LoginResponse;
import com.example.demo.model.entity.User;

public interface UserService {
    User register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
    User getProfile(int userId);
    User updateProfile(int userId, UserUpdateRequest request);
}
