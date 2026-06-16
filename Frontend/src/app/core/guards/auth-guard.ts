import { CanActivateFn } from '@angular/router';
import { inject } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../services/auth';

// CanActivateFn = fonction qui décide si une route est accessible ou non
// Elle s'exécute avant chaque navigation vers une route protégée
export const authGuard: CanActivateFn = (route, state) => {
  const authService = inject(AuthService);
  const router = inject(Router);

  if (authService.isLoggedIn()) {
    return true; // utilisateur connecté → accès autorisé
  }

  // utilisateur non connecté → redirige vers login
  router.navigate(['/login']);
  return false; // accès refusé
};
