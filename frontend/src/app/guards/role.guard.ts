import { Injectable } from '@angular/core';
import { CanActivate, ActivatedRouteSnapshot, RouterStateSnapshot, Router } from '@angular/router';
import { AuthService } from '../services/auth.service';

@Injectable({
  providedIn: 'root'
})
export class RoleGuard implements CanActivate {
  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  canActivate(route: ActivatedRouteSnapshot, _state: RouterStateSnapshot): boolean {
    if (!this.authService.isAuthenticated()) {
      this.router.navigate(['/login']);
      return false;
    }
    const allowedRoles = route.data['roles'] as string[] | undefined;
    if (!allowedRoles?.length) return true;
    const user = this.authService.getCurrentUser();
    if (user && allowedRoles.includes(user.role)) {
      return true;
    }
    this.router.navigate(['/dashboard']);
    return false;
  }
}
