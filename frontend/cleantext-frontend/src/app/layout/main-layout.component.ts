import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterModule } from '@angular/router';
import { AuthService } from '../services/auth.service';

@Component({
  selector: 'app-main-layout',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './main-layout.component.html',
  styleUrl: './main-layout.component.scss'
})
export class MainLayoutComponent {

  constructor(
    private authService: AuthService,
    private router: Router,
  ) {}

  private roleKey = 'ct_role';

  get username(): string | null {
    return this.authService.getUsername();
  }

  onLogout(): void {
    this.authService.logout();
    this.router.navigate(['/auth']);
  }

  goToRooms(): void {
    this.router.navigate(['/rooms']);
  }

  isAdmin(): boolean {
  return this.authService.isAdmin();
  }

}
