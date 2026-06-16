import { Routes } from '@angular/router';
import { LoginComponent } from './pages/login/login';
import { RegisterComponent } from './pages/register/register';
import { TasksComponent } from './pages/tasks/tasks';
import { authGuard } from './core/guards/auth-guard';

export const routes: Routes = [
  // Route par défaut → redirige vers login
  {
    path: '',
    redirectTo: '/login',
    pathMatch: 'full',
  },

  // Page login → accessible sans être connecté
  {
    path: 'login',
    component: LoginComponent,
  },

  // Page register → accessible sans être connecté
  {
    path: 'register',
    component: RegisterComponent,
  },

  // Page tasks → protégée par le guard
  // si pas connecté → redirige automatiquement vers /login
  {
    path: 'tasks',
    component: TasksComponent,
    canActivate: [authGuard], // applique le guard sur cette route
  },

  // Toute URL inconnue → redirige vers login
  {
    path: '**',
    redirectTo: '/login',
  },
];
