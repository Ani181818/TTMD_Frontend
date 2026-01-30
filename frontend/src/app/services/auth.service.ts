import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';
import { environment } from '../../environments/environment';
import { User } from '../models/user.model';
import { LoginRequestDTO } from '../models/login-request.model';

const AUTH_USER_KEY = 'ttmd_current_user';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private readonly apiUrl = `${environment.apiUrl}/auth`;

  constructor(private http: HttpClient) {}

  login(credentials: LoginRequestDTO): Observable<User> {
    return this.http.post<User>(`${this.apiUrl}/login`, credentials).pipe(
      tap(user => this.setCurrentUser(user))
    );
  }

  logout(): void {
    sessionStorage.removeItem(AUTH_USER_KEY);
  }

  setCurrentUser(user: User): void {
    sessionStorage.setItem(AUTH_USER_KEY, JSON.stringify(user));
  }

  getCurrentUser(): User | null {
    const raw = sessionStorage.getItem(AUTH_USER_KEY);
    if (!raw) return null;
    try {
      return JSON.parse(raw) as User;
    } catch {
      return null;
    }
  }

  isAuthenticated(): boolean {
    return this.getCurrentUser() !== null;
  }

  isAdmin(): boolean {
    return this.getCurrentUser()?.role === 'ADMIN';
  }

  isPM(): boolean {
    return this.getCurrentUser()?.role === 'PM';
  }

  isEmployee(): boolean {
    return this.getCurrentUser()?.role === 'EMPLOYEE';
  }

  hasRole(role: string): boolean {
    return this.getCurrentUser()?.role === role;
  }
}
