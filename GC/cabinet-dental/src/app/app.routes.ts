import { Routes } from '@angular/router';
import { AuthGuard } from './core/guards/auth.guard';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', loadComponent: () => import('./pages/login.component').then(m => m.LoginComponent) },
  { path: 'register', loadComponent: () => import('./pages/register.component').then(m => m.RegisterComponent) },
  { path: 'dashboard', canActivate: [AuthGuard], loadComponent: () => import('./pages/dashboard.component').then(m => m.DashboardComponent) },
  { path: 'patients', canActivate: [AuthGuard], loadComponent: () => import('./pages/patients.component').then(m => m.PatientsComponent) },
  { path: 'rendezvous', canActivate: [AuthGuard], loadComponent: () => import('./pages/rendez-vous.component').then(m => m.RendezVousComponent) },
  { path: 'consultations', canActivate: [AuthGuard], loadComponent: () => import('./pages/consultations.component').then(m => m.ConsultationsComponent) },
  { path: 'factures', canActivate: [AuthGuard], loadComponent: () => import('./pages/factures.component').then(m => m.FacturesComponent) },
];
