package com.toi.todo.dto;

import lombok.Data;

// Ce que le client envoie pour se connecter
// { "email": "...", "password": "..." }
@Data
public class LoginRequest {
    private String email;
    private String password;
}