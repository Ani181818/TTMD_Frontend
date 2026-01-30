import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { AuthService } from '../../services/auth.service';
import { DEMO_HINTS } from '../../constants/demo-data';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent {
  loginForm: FormGroup;
  errorMessage = '';
  loading = false;
  demoHints = DEMO_HINTS;

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) {
    this.loginForm = this.fb.group({
      userId: ['', Validators.required],
      passWord: ['', Validators.required]
    });
  }

  onSubmit(): void {
    this.errorMessage = '';
    if (this.loginForm.invalid) {
      this.loginForm.markAllAsTouched();
      return;
    }
    this.loading = true;
    this.authService.login(this.loginForm.value).subscribe({
      next: () => {
        this.loading = false;
        this.router.navigate(['/dashboard']);
      },
      error: (err) => {
        this.loading = false;
        this.errorMessage = err?.error?.message || err?.message || 'Invalid credentials. Please try again.';
      }
    });
  }

  fillDemo(role: 'admin' | 'pm' | 'employee'): void {
    const creds = role === 'admin' ? { userId: 'admin', passWord: 'admin123' }
      : role === 'pm' ? { userId: 'pm1', passWord: 'pm123' }
      : { userId: 'emp1', passWord: 'emp123' };
    this.loginForm.patchValue(creds);
    this.errorMessage = '';
  }
}
