import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NavbarComponent } from './navbar.component';
import { PatientService, Patient } from '../core/services/patient.service';

@Component({
  selector: 'app-patients',
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarComponent],
  templateUrl: './patients.component.html'
})
export class PatientsComponent implements OnInit {
  patients: Patient[] = [];
  showForm = false;
  isEdit = false;
  form: Patient = {
    nom: '',
    prenom: '',
    cin: '',           // ✅ corrigé
    telephone: '',
    email: '',
    dateNaissance: ''
  };

  constructor(private patientService: PatientService) {}

  ngOnInit() { this.loadPatients(); }

  loadPatients() {
    this.patientService.getAll().subscribe(data => this.patients = data);
  }

  openAdd() {
    this.isEdit = false;
    this.form = {
      nom: '',
      prenom: '',
      cin: '',          // ✅ corrigé
      telephone: '',
      email: '',
      dateNaissance: ''
    };
    this.showForm = true;
  }

  openEdit(p: Patient) {
    this.isEdit = true;
    this.form = { ...p };
    this.showForm = true;
  }

  save() {
    if (this.isEdit && this.form.id) {
      this.patientService.update(this.form.id, this.form).subscribe(() => {
        this.loadPatients();
        this.showForm = false;
      });
    } else {
      this.patientService.create(this.form).subscribe(() => {
        this.loadPatients();
        this.showForm = false;
      });
    }
  }

  delete(id: number) {
    if (confirm('Supprimer ce patient ?')) {
      this.patientService.delete(id).subscribe(() => this.loadPatients());
    }
  }
}
