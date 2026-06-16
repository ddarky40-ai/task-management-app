package com.toi.todo.dto;

import lombok.Data;

// Ce que le client envoie en JSON pour s'enregistrer
// { "email": "...", "password": "...", "username": "..." }
@Data
public class RegisterRequest {
    private String email;
    private String password;
    private String username;
}