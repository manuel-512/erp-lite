package com.example.erplite.modules.system.dto;

import lombok.Data;

@Data
public class JwtResponse {
    private String token;
    private String username;
    private Long userId;
    private String role; // Primary role for frontend logic

    public JwtResponse(String token, String username, Long userId, String role) {
        this.token = token;
        this.username = username;
        this.userId = userId;
        this.role = role;
    }
}
