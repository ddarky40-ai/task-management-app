package com.toi.todo.dto;

import lombok.Data;

// Ce que le client envoie pour creer ou modifier une tache
// { "title": "...", "description": "..." }
@Data
public class TaskRequest {
    private String title;
    private String description;
}