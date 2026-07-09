package com.gws.project_crew_management.service;

import com.gws.project_crew_management.dto.request.LoginRequest;
import com.gws.project_crew_management.dto.response.LoginResponse;

public interface AuthService {
    LoginResponse authenticate(LoginRequest loginRequest);
    LoginResponse refreshToken(String refreshToken);
    void logout(String token);
}