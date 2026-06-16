import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable } from 'rxjs';
import { tap } from 'rxjs/operators';

// @Injectable permet d'injecter ce service dans n'importe quel component
@Injectable({
  providedIn: 'root', // disponible partout dans l'app sans l'importer dans un module
})
export class AuthService {
  // URL de base de ton API Spring Boot
  private baseUrl = 'http://localhost:8080/api/auth';

  // HttpClient = outil Angular pour faire des requêtes HTTP (comme axios ou fetch)
  // Router = outil Angular pour naviguer entre les pages
  constructor(
    private http: HttpClient,
    private router: Router,
  ) {}

  // Appelle POST /api/auth/register
  register(username: string, email: string, password: string): Observable<any> {
    return this.http.post(`${this.baseUrl}/register`, { username, email, password });
  }

  // Appelle POST /api/auth/login
  // tap() = exécute une action sur la réponse SANS la modifier
  login(email: string, password: string): Observable<any> {
    return this.http
      .post<{
        token: string;
        email: string;
        username: string;
      }>(`${this.baseUrl}/login`, { email, password })
      .pipe(
        tap((response) => {
          // Stocke le token et les infos utilisateur dans le localStorage
          localStorage.setItem('token', response.token);
          localStorage.setItem('email', response.email);
          localStorage.setItem('username', response.username);
        }),
      );
  }

  // Supprime le token et redirige vers login
  logout(): void {
    localStorage.removeItem('token');
    localStorage.removeItem('email');
    localStorage.removeItem('username');
    this.router.navigate(['/login']);
  }

  // Vérifie si l'utilisateur est connecté
  isLoggedIn(): boolean {
    return !!localStorage.getItem('token'); // !! convertit en boolean
  }

  // Retourne le token stocké
  getToken(): string | null {
    return localStorage.getItem('token');
  }

  // Retourne le username stocké
  getUsername(): string | null {
    return localStorage.getItem('username');
  }
}
