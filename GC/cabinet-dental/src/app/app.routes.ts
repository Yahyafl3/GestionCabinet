import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth.guard'; // ✅ minuscule
import { roleGuard } from './core/guards/role.guard';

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
    canActivate: [authGuard, roleGuard(['ADMIN', 'DENTISTE', 'ASSISTANTE'])]
  },
  {
    path: 'patients',
    loadComponent: () => import('./pages/patients.component').then(m => m.PatientsComponent),
    canActivate: [authGuard, roleGuard(['ADMIN', 'DENTISTE', 'ASSISTANTE'])]
  },
  {
    path: 'rendezvous',
    loadComponent: () => import('./pages/rendez-vous.component').then(m => m.RendezVousComponent),
    canActivate: [authGuard]
  },
  {
    path: 'consultations',
    loadComponent: () => import('./pages/consultations.component').then(m => m.ConsultationsComponent),
    canActivate: [authGuard, roleGuard(['ADMIN', 'DENTISTE', 'ASSISTANTE'])]
  },
  {
    path: 'factures',
    loadComponent: () => import('./pages/factures.component').then(m => m.FacturesComponent),
    canActivate: [authGuard, roleGuard(['ADMIN', 'DENTISTE', 'ASSISTANTE'])]
  },
  { path: '**', redirectTo: 'login' }
];
