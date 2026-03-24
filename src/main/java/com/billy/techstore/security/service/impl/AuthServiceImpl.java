package com.billy.techstore.security.service.impl;

import java.util.Collections;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.billy.techstore.security.dto.RegisterRequest;
import com.billy.techstore.security.jwt.service.JwtService;
import com.billy.techstore.security.service.AuthService;
import com.billy.techstore.user.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl  implements AuthService{
    private final UserService userService;
    private final JwtService jwtService;
    
    @Override
    public Map<String, String> getToken(String username) {
        return Collections.singletonMap("token", jwtService.generateToken(username));
    }

    @Override
    public Map<String, Object> register(RegisterRequest request) {
        return Collections.singletonMap("user", userService.register(request));
    }

}
