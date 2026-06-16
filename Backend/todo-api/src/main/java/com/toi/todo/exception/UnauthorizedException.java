package com.toi.todo.exception;

// Exception lancee quand un utilisateur essaie d'acceder
// a une ressource qui ne lui appartient pas
public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}