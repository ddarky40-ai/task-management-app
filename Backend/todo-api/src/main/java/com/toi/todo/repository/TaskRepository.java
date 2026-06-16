package com.toi.todo.repository;

import com.toi.todo.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Recupere toutes les taches d'un utilisateur specifique
    // Utilise JOIN FETCH pour charger l'utilisateur en même temps et éviter le N+1
    @Query("SELECT t FROM Task t JOIN FETCH t.user WHERE t.user.id = :userId")
    List<Task> findByUserIdWithUser(@Param("userId") Long userId);

    // Recupere les taches filtrees par statut pour un utilisateur
    // SQL genere : SELECT * FROM tasks WHERE user_id = ? AND completed = ?
    List<Task> findByUserIdAndCompleted(Long userId, boolean completed);
}