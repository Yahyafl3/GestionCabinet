import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth.guard'; // ✅ minuscule

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  {
    path: 'login',
    loadComponent: () => import('./pages/login.component').then(m => m.LoginComponent)
  },
  {
    path: 'register',
    loadComponent: () => import('./pages/register.component').then(m => m.RegisterComponent)
  },
  {
    path: 'dashboard',
    loadComponent: () => import('./pages/dashboard.component').then(m => m.DashboardComponent),
    canActivate: [authGuard]
  },
  {
    path: 'patients',
    loadComponent: () => import('./pages/patients.component').then(m => m.PatientsComponent),
    canActivate: [authGuard]
  },
  {
    path: 'rendezvous',
    loadComponent: () => import('./pages/rendez-vous.component').then(m => m.RendezVousComponent),
    canActivate: [authGuard]
  },
  {
    path: 'consultations',
    loadComponent: () => import('./pages/consultations.component').then(m => m.ConsultationsComponent),
    canActivate: [authGuard]
  },
  {
    path: 'factures',
    loadComponent: () => import('./pages/factures.component').then(m => m.FacturesComponent),
    canActivate: [authGuard]
  },
  { path: '**', redirectTo: 'login' }
];
