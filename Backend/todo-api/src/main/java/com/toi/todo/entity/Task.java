package com.toi.todo.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;         // <-- AJOUT
import lombok.EqualsAndHashCode; // <-- AJOUT
import com.fasterxml.jackson.annotation.JsonIgnore; // <-- AJOUT
import jakarta.persistence.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @Builder.Default
    private boolean completed = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @ToString.Exclude             // <-- AJOUT : Empêche Lombok de forcer le chargement
    @EqualsAndHashCode.Exclude    // <-- AJOUT : Empêche Lombok de forcer le chargement
    @JsonIgnore                   // <-- AJOUT : Sécurise la sérialisation JSON
    private User user;
}