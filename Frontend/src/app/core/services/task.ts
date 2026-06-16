import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { timeout, shareReplay } from 'rxjs/operators';

// Interface TypeScript = définit la forme d'un objet
// Comme un DTO en Spring Boot
export interface Task {
  id: number;
  title: string;
  description: string;
  completed: boolean;
  ownerEmail: string;
}

@Injectable({
  providedIn: 'root',
})
export class TaskService {
  private baseUrl = 'http://localhost:8080/api/tasks';
  private tasksCache$: Observable<Task[]> | null = null;

  constructor(private http: HttpClient) {}

  // GET /api/tasks → retourne la liste des tâches
  // timeout() = limite à 10 secondes pour éviter que ça traîne indéfiniment
  // shareReplay() = cache les résultats et évite les requêtes dupliquées
  getTasks(): Observable<Task[]> {
    if (!this.tasksCache$) {
      this.tasksCache$ = this.http.get<Task[]>(this.baseUrl).pipe(
        timeout(10000), // timeout après 10 secondes
        shareReplay(1)  // cache et partage la réponse avec les autres souscripteurs
      );
    }
    return this.tasksCache$;
  }

  // Invalide le cache (à appeler après chaque modification)
  invalidateCache(): void {
    this.tasksCache$ = null;
  }

  // GET /api/tasks/{id} → retourne une tâche
  getTask(id: number): Observable<Task> {
    return this.http.get<Task>(`${this.baseUrl}/${id}`);
  }

  // POST /api/tasks → crée une tâche
  createTask(title: string, description: string): Observable<Task> {
    return this.http.post<Task>(this.baseUrl, { title, description });
  }

  // PUT /api/tasks/{id} → modifie une tâche
  updateTask(id: number, title: string, description: string): Observable<Task> {
    return this.http.put<Task>(`${this.baseUrl}/${id}`, { title, description });
  }

  // DELETE /api/tasks/{id} → supprime une tâche
  deleteTask(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }

  // PATCH /api/tasks/{id}/toggle → bascule completed true/false
  toggleTask(id: number): Observable<Task> {
    return this.http.patch<Task>(`${this.baseUrl}/${id}/toggle`, {});
  }

  // Invalide et recharge le cache
  reloadTasks(): Observable<Task[]> {
    this.invalidateCache();
    return this.getTasks();
  }
}
