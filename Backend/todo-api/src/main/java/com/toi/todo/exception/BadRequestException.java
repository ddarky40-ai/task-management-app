package com.toi.todo.exception;

// Exception lancee quand les donnees envoyees sont invalides
// Equivalent d'un Http400 en Django
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}