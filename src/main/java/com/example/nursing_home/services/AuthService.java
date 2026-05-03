package com.example.nursing_home.services;

import com.example.nursing_home.model.Dto.Request.LoginRequestDTO;
import com.example.nursing_home.model.Dto.Request.RegisterRequestDTO;
import com.example.nursing_home.model.Dto.Response.LoginResponseDTO;

public interface AuthService {
    LoginResponseDTO login(LoginRequestDTO loginRequest);
    boolean validateToken(String token);
    String getUsernameFromToken(String token);
    void register(RegisterRequestDTO request);
}