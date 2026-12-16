import { Component, inject, ViewChild } from '@angular/core';
import { Router, RouterOutlet } from '@angular/router';
import { Menu } from './features/menu/menu';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, Menu],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  router = inject(Router);
  @ViewChild(Menu) menu!: Menu;

  toggleMenu() {
    if (this.menu) {
      this.menu.toggleSidebar();
    }
  }
}