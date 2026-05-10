import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NavbarComponent } from './navbar.component';
import { PrescriptionService, Prescription } from '../core/services/prescription.service';

@Component({
  selector: 'app-prescriptions',
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarComponent],
  templateUrl: './prescriptions.component.html'
})
export class PrescriptionsComponent implements OnInit {
  prescriptions: Prescription[] = [];
  showForm = false;
  isEdit = false;
  error = '';

  form: Prescription = this.empty();

  constructor(private prescriptionService: PrescriptionService) {}

  ngOnInit() { this.load(); }

  load() {
    this.prescriptionService.getAll().subscribe({
      next: data => this.prescriptions = data,
      error: () => this.error = 'Erreur lors du chargement.'
    });
  }

  empty(): Prescription {
    return { medicaments: '', dosage: '', duree: '', consultationId: 0 };
  }

  openAdd() {
    this.isEdit = false;
    this.form = this.empty();
    this.showForm = true;
    this.error = '';
  }

  openEdit(p: Prescription) {
    this.isEdit = true;
    this.form = { ...p };
    this.showForm = true;
    this.error = '';
  }

  save() {
    const payload = { ...this.form, consultationId: Number(this.form.consultationId) };
    if (this.isEdit && this.form.id) {
      this.prescriptionService.update(this.form.id, payload).subscribe({
        next: () => { this.load(); this.showForm = false; },
        error: err => this.error = err?.error?.message || 'Erreur lors de la modification.'
      });
    } else {
      this.prescriptionService.create(payload).subscribe({
        next: () => { this.load(); this.showForm = false; },
        error: err => this.error = err?.error?.message || 'Erreur lors de la création.'
      });
    }
  }

  delete(id: number) {
    if (confirm('Supprimer cette prescription ?')) {
      this.prescriptionService.delete(id).subscribe(() => this.load());
    }
  }
}
