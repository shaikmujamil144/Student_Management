package com.enterprise.studentmanagement.service;

import com.enterprise.studentmanagement.dto.auth.AuthResponse;
import com.enterprise.studentmanagement.dto.auth.LoginRequest;
import com.enterprise.studentmanagement.dto.auth.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
