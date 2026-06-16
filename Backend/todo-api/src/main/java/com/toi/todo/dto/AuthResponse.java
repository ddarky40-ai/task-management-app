package com.toi.todo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

// Ce qu'on renvoie au client apres un login ou register reussi
// { "token": "eyJ...", "email": "...", "username": "..." }
@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;   // Le JWT qu'on generera plus tard
    private String email;
    private String username;
}