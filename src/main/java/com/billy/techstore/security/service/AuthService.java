package com.billy.techstore.security.service;

import java.util.Map;
import com.billy.techstore.security.dto.RegisterRequest;

public interface AuthService {
    Map<String, String> getToken(String username);
    Map<String, Object> register(RegisterRequest request);
}
