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

  constructor(
    private patientService: PatientService,
    private rendezVousService: RendezVousService,
    private consultationService: ConsultationService,
    private factureService: FactureService
  ) {}

  ngOnInit() {
    this.patientService.getAll().subscribe(data => this.totalPatients = data.length);
    this.rendezVousService.getAll().subscribe(data => this.totalRendezVous = data.length);
    this.consultationService.getAll().subscribe(data => this.totalConsultations = data.length);
    this.factureService.getAll().subscribe(data => this.totalFactures = data.length);
  }
}
