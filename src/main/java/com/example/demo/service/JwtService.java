package com.example.demo.service;

import org.springframework.stereotype.Service;

import java.util.Base64;

@Service
public class JwtService {

    private static final String SECRET_KEY = "una-chiave-segreta-lunga-ma-non-troppo";

    public boolean isValid(String token) {
        return token != null && token.startsWith("Bearer ") && token.length() > 10;
    }

    public String getRoleFromToken(String token) {
        try {
            String cleaned = token.replace("Bearer ", "");
            byte[] decoded = Base64.getDecoder().decode(cleaned);
            String decodedStr = new String(decoded);

            if (decodedStr.contains("ADMIN")) {
                return "ADMIN";
            } else {
                return "CLIENTE";
            }
        } catch (Exception e) {
            return null;
        }
    }
}

