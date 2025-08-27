package com.example.zidio.DTO;

public class AuthResponse {

    private String token;
    private String message;

    public AuthResponse(String token, String message) {
        this.token = token;
        this.message = message;
    }

    // GETTERS ARE REQUIRED FOR JSON CONVERSION
    public String getToken() {
        return token;
    }

    public String getMessage() {
        return message;
    }
}