package com.toi.todo.service;

import com.toi.todo.dto.TaskRequest;
import com.toi.todo.dto.TaskResponse;
import com.toi.todo.entity.Task;
import com.toi.todo.entity.User;
import com.toi.todo.exception.ResourceNotFoundException;
import com.toi.todo.exception.UnauthorizedException;
import com.toi.todo.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // <-- AJOUT

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional // <-- AJOUT : Règle le problème du chargement Lazy de l'email
public class TaskService {

    private final TaskRepository taskRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    private TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.isCompleted(),
                task.getUser().getEmail()
        );
    }

    public List<TaskResponse> getAllTasks(User currentUser) {
        return taskRepository.findByUserIdWithUser(currentUser.getId())
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public TaskResponse getTaskById(Long id, User currentUser) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tache non trouvee"));

        if (!task.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedException("Acces refuse");
        }

        return toResponse(task);
    }

    public TaskResponse createTask(TaskRequest request, User currentUser) {
        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .user(currentUser)
                .build();

        return toResponse(taskRepository.save(task));
    }

    public TaskResponse updateTask(Long id, TaskRequest request, User currentUser) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tache non trouvee"));

        if (!task.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedException("Acces refuse");
        }

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());

        return toResponse(taskRepository.save(task));
    }

    public void deleteTask(Long id, User currentUser) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tache non trouvee"));

        if (!task.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedException("Acces refuse");
        }

        taskRepository.deleteById(id);
    }

    public TaskResponse toggleComplete(Long id, User currentUser) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tache non trouvee"));

        if (!task.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedException("Acces refuse");
        }

        task.setCompleted(!task.isCompleted());
        return toResponse(taskRepository.save(task));
    }
}