import { Routes } from '@angular/router';
import { authGuard } from './guard/auth.guard';

export const routes: Routes = [
  {
    path: '',
    redirectTo: '/login',
    pathMatch: 'full'
  },
  {
    path: 'employees',
    canActivate: [authGuard],
    loadComponent: () =>
      import('./features/employees/employee-list/employee-list')
        .then(m => m.EmployeeList)
  },
  {
    path: 'employees/add',
    canActivate: [authGuard],
    loadComponent: () =>
        import('./features/employees/employee-form/employee-form')
        .then(m => m.EmployeeForm)
  },
  {
    path: 'employees/:id',
    canActivate: [authGuard],
    loadComponent: () =>
      import('./features/employees/employee-detail/employee-detail')
        .then(m => m.EmployeeDetail)
  }, 
  {
    path: 'employees/edit/:id',
    canActivate: [authGuard],
    loadComponent: () =>
      import('./features/employees/employee-form/employee-form')
        .then(m => m.EmployeeForm)
  },
  {
    path: 'login',
    loadComponent: () =>
      import('./features/login/login')
        .then(m => m.Login)
  },
  {
    path: 'register',
    loadComponent: () =>
      import('./features/register/register')
        .then(m => m.Register)
  }
];
