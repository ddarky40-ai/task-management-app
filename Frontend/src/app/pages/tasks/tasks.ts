import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgIf, NgFor, NgClass } from '@angular/common';
import { TaskService, Task } from '../../core/services/task';
import { AuthService } from '../../core/services/auth';

@Component({
  selector: 'app-tasks',
  imports: [FormsModule, NgIf, NgFor, NgClass],
  templateUrl: './tasks.html',
  styleUrl: './tasks.css',
})
export class TasksComponent implements OnInit {
  tasks: Task[] = [];

  newTitle: string = '';
  newDescription: string = '';

  editingTask: Task | null = null;
  editTitle: string = '';
  editDescription: string = '';

  isLoading: boolean = false;
  isCreating: boolean = false;
  errorMessage: string = '';

  username: string = '';

  constructor(
    private taskService: TaskService,
    private authService: AuthService,
    private cdr: ChangeDetectorRef,
  ) {}

  ngOnInit(): void {
    this.username = this.authService.getUsername() || '';
    this.loadTasks();
  }

  loadTasks(): void {
    this.isLoading = true;
    this.taskService.getTasks().subscribe({
      next: (tasks) => {
        this.tasks = tasks;
        this.isLoading = false;
        this.cdr.detectChanges();
      },
      error: () => {
        this.errorMessage = 'Erreur lors du chargement des tâches';
        this.isLoading = false;
        this.cdr.detectChanges();
      },
    });
  }

  createTask(): void {
    if (!this.newTitle.trim()) return;
    this.isCreating = true;

    this.taskService.createTask(this.newTitle, this.newDescription).subscribe({
      next: (task) => {
        this.tasks.push(task);
        this.newTitle = '';
        this.newDescription = '';
        this.isCreating = false;
        this.cdr.detectChanges();
      },
      error: () => {
        this.errorMessage = 'Erreur lors de la création de la tâche';
        this.isCreating = false;
        this.cdr.detectChanges();
      },
    });
  }

  startEdit(task: Task): void {
    this.editingTask = task;
    this.editTitle = task.title;
    this.editDescription = task.description;
  }

  cancelEdit(): void {
    this.editingTask = null;
    this.editTitle = '';
    this.editDescription = '';
  }

  saveEdit(): void {
    if (!this.editingTask || !this.editTitle.trim()) return;

    this.taskService
      .updateTask(this.editingTask.id, this.editTitle, this.editDescription)
      .subscribe({
        next: (updatedTask) => {
          const index = this.tasks.findIndex((t) => t.id === updatedTask.id);
          if (index !== -1) this.tasks[index] = updatedTask;
          this.cancelEdit();
          this.cdr.detectChanges();
        },
        error: () => {
          this.errorMessage = 'Erreur lors de la modification';
          this.cdr.detectChanges();
        },
      });
  }

  deleteTask(id: number): void {
    this.taskService.deleteTask(id).subscribe({
      next: () => {
        this.tasks = this.tasks.filter((t) => t.id !== id);
        this.cdr.detectChanges();
      },
      error: () => {
        this.errorMessage = 'Erreur lors de la suppression';
        this.cdr.detectChanges();
      },
    });
  }

  toggleTask(id: number): void {
    this.taskService.toggleTask(id).subscribe({
      next: (updatedTask) => {
        const index = this.tasks.findIndex((t) => t.id === updatedTask.id);
        if (index !== -1) this.tasks[index] = updatedTask;
        this.cdr.detectChanges();
      },
      error: () => {
        this.errorMessage = 'Erreur lors de la mise à jour';
        this.cdr.detectChanges();
      },
    });
  }

  // trackBy pour optimiser le rendu du *ngFor
  // Évite de recréer la DOM à chaque détection de changement
  trackByTaskId(index: number, task: Task): number {
    return task.id;
  }

  logout(): void {
    this.authService.logout();
  }
}
