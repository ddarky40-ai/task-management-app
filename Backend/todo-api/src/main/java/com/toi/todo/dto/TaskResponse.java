package com.toi.todo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

// Ce qu'on renvoie au client - jamais l'entite directement
// On expose uniquement ce dont le client a besoin
@Data
@AllArgsConstructor
public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private boolean completed;
    private String ownerEmail; // juste pour savoir a qui appartient la tache
}