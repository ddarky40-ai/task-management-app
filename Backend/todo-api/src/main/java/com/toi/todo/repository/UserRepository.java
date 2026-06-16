package com.toi.todo.repository;

import com.toi.todo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

// JpaRepository<User, Long> = Repository pour l'entite User, dont la cle primaire est Long
// Spring genere automatiquement : findAll(), findById(), save(), deleteById(), etc.
// C'est l'equivalent de User.objects (Django) ou User::find() (Laravel)
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring lit le nom de la methode et genere le SQL automatiquement :
    // SELECT * FROM users WHERE email = ?
    Optional<User> findByEmail(String email);

    // SELECT COUNT(*) > 0 FROM users WHERE email = ?
    boolean existsByEmail(String email);
}