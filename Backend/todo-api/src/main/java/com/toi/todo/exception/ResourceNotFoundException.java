package com.toi.todo.exception;

// Exception lancee quand une ressource n'existe pas en BDD
// Equivalent d'un Http404 en Django ou abort(404) en Laravel
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}