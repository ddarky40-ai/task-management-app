import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';

// Component racine de l'app
// Il sert juste de "shell" qui contient le router-outlet
@Component({
  selector: 'app-root',
  imports: [RouterOutlet], // importe RouterOutlet pour que <router-outlet /> fonctionne
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class AppComponent {
  title = 'todo-app';
}
