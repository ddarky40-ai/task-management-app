package com.toi.todo.controller;

import com.toi.todo.dto.AuthResponse;
import com.toi.todo.dto.RegisterRequest;
import com.toi.todo.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.toi.todo.dto.LoginRequest;
// @RestController = Controller qui retourne du JSON automatiquement
// (combine @Controller + @ResponseBody)
@RestController

// @RequestMapping = prefixe commun a tous les endpoints de ce controller
// Tous les endpoints ici commenceront par /api/auth
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // POST /api/auth/register
    // @RequestBody = Spring lit le JSON du body et le convertit en RegisterRequest
    // ResponseEntity = permet de controler le status HTTP retourne (201, 400, etc.)
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        // HTTP 201 Created = ressource creee avec succes (comme en REST standard)
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Ajoute cette methode dans la classe AuthController
// POST /api/auth/login
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response); // HTTP 200
    }
}