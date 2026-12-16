import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { inject } from '@angular/core';
import { AuthService } from '../../services/auth';
import { Router, RouterLink } from '@angular/router';

@Component({
  imports: [ReactiveFormsModule, RouterLink],
  selector: 'app-login',
  styleUrl: './login.css',
  templateUrl: './login.html',
})
export class Login {
  private fb = new FormBuilder();
  authService = inject(AuthService);
  router = inject(Router);
  loginForm = this.fb.group({
    username: ["", [Validators.required]],
    password: ["", [Validators.required]]
  });

  onLogin() {
    if (this.loginForm.valid){
      this.authService.login(
        this.loginForm.get('username')?.value ?? '',
        this.loginForm.get('password')?.value ?? ''
      ).subscribe({
        next: (response) => {
          localStorage.setItem('token', response.token);
          localStorage.setItem('role', response.role);
          alert('Login successful');
          this.router.navigate(['/employees']);
        },
        error: (err) => {
          alert(err.status === 401 ? 'Invalid credentials' : 'Login failed' );
        }
      });
    }
  }
}
