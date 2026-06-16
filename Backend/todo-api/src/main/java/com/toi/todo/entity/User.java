package com.toi.todo.entity;

// Les imports Lombok : génère automatiquement getters, setters,
// constructeurs sans qu'on les écrive (ça évite 50 lignes de code)
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Les imports JPA : ce sont les annotations qui mappent
// cette classe Java vers une table SQL
import jakarta.persistence.*;

@Data               // Lombok : génère tous les getters + setters automatiquement
@Builder            // Lombok : permet de faire User.builder().email("...").build()
@NoArgsConstructor  // Lombok : génère un constructeur vide User()
@AllArgsConstructor // Lombok : génère un constructeur avec tous les champs
@Entity             // JPA : dit à Hibernate que cette classe = une table en BDD
@Table(name = "users") // JPA : le nom de la table SQL sera "users"
public class User {

    @Id // JPA : ce champ est la clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment (1, 2, 3...)
    private Long id;

    @Column(unique = true, nullable = false) // Email obligatoire et unique
    private String email;

    @Column(nullable = false) // Champ obligatoire en BDD
    private String password; // Sera hashé plus tard avec BCrypt

    @Column(nullable = false)
    private String username;
}