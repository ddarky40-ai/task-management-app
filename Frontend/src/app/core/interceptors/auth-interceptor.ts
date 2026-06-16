import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';
import { AuthService } from '../services/auth';
import { Router } from '@angular/router';

// HttpInterceptorFn = le nouveau format standalone d'interceptor (Angular 21)
// Il s'exécute automatiquement avant CHAQUE requête HTTP de l'app
export const authInterceptor: HttpInterceptorFn = (req, next) => {
  // inject() = façon moderne de récupérer un service dans une fonction
  const authService = inject(AuthService);
  const router = inject(Router);

  const token = authService.getToken();

  // Si on a un token, on clone la requête et on ajoute le header Authorization
  if (token) {
    const authReq = req.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`, // format attendu par Spring Boot
      },
    });
    return next(authReq).pipe(
      catchError((error) => {
        // Si erreur 401 (token expiré/invalide), on logout et redirige vers login
        if (error.status === 401) {
          authService.logout();
          // router.navigate(['/login']); // déjà appelé dans logout()
        }
        return throwError(() => error);
      })
    );
  }

  return next(req); // envoie la requête normale si pas de token
};
