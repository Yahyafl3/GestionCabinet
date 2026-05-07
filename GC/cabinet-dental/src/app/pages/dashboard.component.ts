import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NavbarComponent } from './navbar.component';
import { PatientService } from '../core/services/patient.service';
import { RendezVousService } from '../core/services/rendez-vous.service';
import { ConsultationService } from '../core/services/consultation.service';
import { FactureService } from '../core/services/facture.service';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, NavbarComponent],
  templateUrl: './dashboard.component.html'
})
export class DashboardComponent implements OnInit {
  totalPatients = 0;
  totalRendezVous = 0;
  totalConsultations = 0;
  totalFactures = 0;
  loading = true;
  error = '';

  constructor(
    private patientService: PatientService,
    private rendezVousService: RendezVousService,
    private consultationService: ConsultationService,
    private factureService: FactureService
  ) {}

  ngOnInit() {
    this.loadDashboardData();
  }

  loadDashboardData() {
    this.loading = true;
    this.error = '';

    // Charger les patients
    this.patientService.getAll().subscribe({
      next: (data) => {
        this.totalPatients = data?.length || 0;
      },
      error: (err) => {
        console.error('Erreur lors du chargement des patients:', err);
        this.totalPatients = 0;
      }
    });

    // Charger les rendez-vous
    this.rendezVousService.getAll().subscribe({
      next: (data) => {
        this.totalRendezVous = data?.length || 0;
      },
      error: (err) => {
        console.error('Erreur lors du chargement des rendez-vous:', err);
        this.totalRendezVous = 0;
      }
    });

    // Charger les consultations
    this.consultationService.getAll().subscribe({
      next: (data) => {
        this.totalConsultations = data?.length || 0;
      },
      error: (err) => {
        console.error('Erreur lors du chargement des consultations:', err);
        this.totalConsultations = 0;
      }
    });

    // Charger les factures
    this.factureService.getAll().subscribe({
      next: (data) => {
        this.totalFactures = data?.length || 0;
      },
      error: (err) => {
        console.error('Erreur lors du chargement des factures:', err);
        this.totalFactures = 0;
      },
      complete: () => {
        this.loading = false;
      }
    });
  }
}
