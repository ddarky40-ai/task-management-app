import { ApplicationConfig } from '@angular/core';
import { provideRouter } from '@angular/router';
import { provideHttpClient, withInterceptors } from '@angular/common/http';

import { routes } from './app.routes';
import { authInterceptor } from './core/interceptors/auth-interceptor';

// app.config.ts = le fichier de configuration globale de l'app
// C'est ici qu'on branche tous les services globaux
// Equivalent du AppModule dans l'ancien Angular
export const appConfig: ApplicationConfig = {
  providers: [
    // Branche le router avec nos routes définies dans app.routes.ts
    provideRouter(routes),

    // Branche HttpClient + notre interceptor JWT
    // withInterceptors() = enregistre l'interceptor pour toutes les requêtes HTTP
    provideHttpClient(withInterceptors([authInterceptor])),
  ],
};
