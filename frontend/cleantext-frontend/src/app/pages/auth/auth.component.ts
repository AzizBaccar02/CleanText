import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-auth',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './auth.component.html',
  styleUrl: './auth.component.scss'
})
export class AuthComponent {

  username = '';
  password = '';
  confirmPassword = '';
  isLoginMode = true;
  errorMsg: string | null = null;
  loading = false;

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  onSubmit() {
    // simple check frontend
    if (!this.username || !this.password) {
      this.errorMsg = 'Username and password are required';
      return;
    }

    if (!this.isLoginMode && this.password !== this.confirmPassword) {
      this.errorMsg = 'Passwords do not match';
      return;
    }

    this.errorMsg = null;
    this.loading = true;

    if (this.isLoginMode) {
      this.authService.login(this.username, this.password).subscribe({
        next: () => {
          this.loading = false;
          this.router.navigate(['/rooms']);
        },
        error: (err) => {
          console.error(err);
          this.loading = false;
          this.errorMsg = err?.error?.message || 'Login failed';
        }
      });
    } else {
      this.authService.register(this.username, this.password).subscribe({
        next: () => {
          this.loading = false;
          this.isLoginMode = true;
          this.password = '';
          this.confirmPassword = '';
          this.errorMsg = null;

        },
        error: (err) => {
          console.error(err);
          this.loading = false;
          this.errorMsg = err?.error?.message || 'Register failed';
        }
      });
    }
  }

  switchMode() {
    this.isLoginMode = !this.isLoginMode;
    this.errorMsg = null;
    this.password = '';
    this.confirmPassword = '';
  }
}
