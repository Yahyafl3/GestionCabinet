import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { NavbarComponent } from './navbar.component';
import { PatientService } from '../core/services/patient.service';
import { RendezVousService } from '../core/services/rendez-vous.service';
import { ConsultationService } from '../core/services/consultation.service';
import { FactureService } from '../core/services/facture.service';
import { PrescriptionService } from '../core/services/prescription.service';
import { AuthService } from '../core/services/auth.service';
import { forkJoin, of } from 'rxjs';
import { catchError } from 'rxjs/operators';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, NavbarComponent, RouterLink],
  templateUrl: './dashboard.component.html'
})
export class DashboardComponent implements OnInit {
  totalPatients = 0;
  totalRendezVous = 0;
  totalConsultations = 0;
  totalFactures = 0;
  totalPrescriptions = 0;
  loading = true;

  constructor(
    private patientService: PatientService,
    private rendezVousService: RendezVousService,
    private consultationService: ConsultationService,
    private factureService: FactureService,
    private prescriptionService: PrescriptionService,
    public authService: AuthService
  ) {}

  get role(): string | null { return this.authService.getRole(); }
  get username(): string | null { return this.authService.getUsername(); }

  ngOnInit() { this.load(); }

  load() {
    this.loading = true;

    // Chaque appel retourne [] en cas d'erreur (403, 500, etc.)
    // forkJoin attend que TOUS terminent avant de passer loading = false
    forkJoin({
      patients:      this.patientService.getAll().pipe(catchError(() => of([]))),
      rendezvous:    this.rendezVousService.getAll().pipe(catchError(() => of([]))),
      consultations: this.consultationService.getAll().pipe(catchError(() => of([]))),
      prescriptions: this.prescriptionService.getAll().pipe(catchError(() => of([]))),
      factures:      this.factureService.getAll().pipe(catchError(() => of([])))
    }).subscribe({
      next: (data) => {
        this.totalPatients      = data.patients.length;
        this.totalRendezVous    = data.rendezvous.length;
        this.totalConsultations = data.consultations.length;
        this.totalPrescriptions = data.prescriptions.length;
        this.totalFactures      = data.factures.length;
        this.loading = false;
      },
      error: () => {
        this.loading = false;
      }
    });
  }
}
