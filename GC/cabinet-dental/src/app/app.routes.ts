import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth.guard';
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
    canActivate: [authGuard, roleGuard(['ADMIN', 'ASSISTANTE'])]
  },
  {
    path: 'rendezvous',
    loadComponent: () => import('./pages/rendez-vous.component').then(m => m.RendezVousComponent),
    canActivate: [authGuard, roleGuard(['ADMIN', 'ASSISTANTE'])]
  },
  {
    path: 'consultations',
    loadComponent: () => import('./pages/consultations.component').then(m => m.ConsultationsComponent),
    canActivate: [authGuard, roleGuard(['ADMIN', 'DENTISTE'])]
  },
  {
    path: 'prescriptions',
    loadComponent: () => import('./pages/prescriptions.component').then(m => m.PrescriptionsComponent),
    canActivate: [authGuard, roleGuard(['ADMIN', 'DENTISTE'])]
  },
  {
    path: 'factures',
    loadComponent: () => import('./pages/factures.component').then(m => m.FacturesComponent),
    canActivate: [authGuard, roleGuard(['ADMIN', 'DENTISTE', 'ASSISTANTE'])]
  },
  {
    path: 'calendrier',
    loadComponent: () => import('./pages/calendrier.component').then(m => m.CalendrierComponent),
    canActivate: [authGuard, roleGuard(['ADMIN', 'DENTISTE', 'ASSISTANTE'])]
  },
  {
    path: 'admin',
    loadComponent: () => import('./pages/admin.component').then(m => m.AdminComponent),
    canActivate: [authGuard, roleGuard(['ADMIN'])]
  },
  { path: '**', redirectTo: 'login' }
];
