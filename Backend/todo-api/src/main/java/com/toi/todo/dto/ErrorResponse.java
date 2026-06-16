package com.toi.todo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

// Structure JSON retournee a chaque erreur
// { "status": 404, "message": "Tache non trouvee", "timestamp": "2026-..." }
@Data
@AllArgsConstructor
public class ErrorResponse {
    private int status;
    private String message;
    private LocalDateTime timestamp;
}