import { Component, inject } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth';

@Component({
  imports: [CommonModule, ReactiveFormsModule],
  selector: 'app-register',
  styleUrl: './register.css',
  templateUrl: './register.html',
})
export class Register {
  private fb = inject(FormBuilder);
  private auth = inject(AuthService);
  private router = inject(Router);

  registerForm: FormGroup = this.fb.group({
    username: ['', Validators.required],
    password: ['', Validators.required]
  });

  onRegister(){
    if (this.registerForm.invalid) {
      this.registerForm.markAllAsTouched();
      return;
  }
  const { username, password}  = this.registerForm.getRawValue();
  this.auth.register(username, password).subscribe({
    next: () =>{
      alert('Account created successfully');
      this.router.navigate(['/login']);
    },
    error: (err) =>{
      if (err.status === 409){
        alert('Username already exists');
      } else if (err.status === 400){
        alert('Check your username and password');
      } else {
        alert('An error occurred');
      }
    }
  });
  

  }
}
