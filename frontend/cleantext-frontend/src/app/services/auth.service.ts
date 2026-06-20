import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';

// matches UserDto from backend
export interface UserDto {
  id: number;
  username: string;
  role: 'USER' | 'ADMIN';
  createdAt: string;
}

// matches AuthResponse from backend
export interface AuthResponse {
  token: string;
  user: UserDto;
}

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private apiUrl = 'http://localhost:8080/api/auth';

  // storage keys (you can keep these names)
  private tokenKey = 'auth_token';
  private usernameKey = 'auth_username';
  private roleKey = 'ct_role';

  constructor(private http: HttpClient) {}

  login(username: string, password: string): Observable<AuthResponse> {
    return this.http.post<AuthResponse>(`${this.apiUrl}/login`, { username, password })
      .pipe(
        tap(res => {
          // save token + username + role
          localStorage.setItem(this.tokenKey, res.token);
          localStorage.setItem(this.usernameKey, res.user.username);
          localStorage.setItem(this.roleKey, res.user.role);
        })
      );
  }

  register(username: string, password: string): Observable<AuthResponse> {
    // you said: after register you go back to login
    // so we don't auto-login here, just return the response
    return this.http.post<AuthResponse>(`${this.apiUrl}/register`, { username, password });
  }

  getToken(): string | null {
    return localStorage.getItem(this.tokenKey);
  }

  getUsername(): string | null {
    return localStorage.getItem(this.usernameKey);
  }

  getRole(): string | null {
    return localStorage.getItem(this.roleKey);
  }

  isAdmin(): boolean {
    return this.getRole() === 'ADMIN';
  }

  isLoggedIn(): boolean {
    return !!this.getToken();
  }

  logout(): void {
    localStorage.removeItem(this.tokenKey);
    localStorage.removeItem(this.usernameKey);
    localStorage.removeItem(this.roleKey);
  }
}
