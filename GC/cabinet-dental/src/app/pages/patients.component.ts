import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NavbarComponent } from './navbar.component';
import { PatientService, Patient } from '../core/services/patient.service';
import { OcrService, ScanCIN } from '../core/services/ocr.service';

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

  // Scan CIN
  showScanForm = false;
  selectedPatientId: number | null = null;
  selectedFile: File | null = null;
  scanResult: ScanCIN | null = null;
  scanLoading = false;
  scanError = '';

  form: Patient = this.emptyForm();

  constructor(
    private patientService: PatientService,
    private ocrService: OcrService
  ) {}

  ngOnInit() { this.load(); }

  load() {
    this.patientService.getAll().subscribe(data => this.patients = data);
  }

  emptyForm(): Patient {
    return { nom: '', prenom: '', cin: '', telephone: '', email: '', dateNaissance: '' };
  }

  openAdd() {
    this.isEdit = false;
    this.form = this.emptyForm();
    this.showForm = true;
    this.showScanForm = false;
  }

  openEdit(p: Patient) {
    this.isEdit = true;
    this.form = { ...p };
    this.showForm = true;
    this.showScanForm = false;
  }

  save() {
    if (this.isEdit && this.form.id) {
      this.patientService.update(this.form.id, this.form).subscribe(() => {
        this.load(); this.showForm = false;
      });
    } else {
      this.patientService.create(this.form).subscribe(() => {
        this.load(); this.showForm = false;
      });
    }
  }

  delete(id: number) {
    if (confirm('Supprimer ce patient ?')) {
      this.patientService.delete(id).subscribe(() => this.load());
    }
  }

  // ── Scan CIN ──────────────────────────────────────────────────

  openScan(patientId: number) {
    this.selectedPatientId = patientId;
    this.showScanForm = true;
    this.showForm = false;
    this.scanResult = null;
    this.scanError = '';
    this.selectedFile = null;
  }

  onFileSelected(event: Event) {
    const input = event.target as HTMLInputElement;
    if (input.files && input.files.length > 0) {
      this.selectedFile = input.files[0];
    }
  }

  scanCIN() {
    if (!this.selectedPatientId || !this.selectedFile) {
      this.scanError = 'Veuillez sélectionner un fichier image.';
      return;
    }
    this.scanLoading = true;
    this.scanError = '';
    this.scanResult = null;

    this.ocrService.scanCIN(this.selectedPatientId, this.selectedFile).subscribe({
      next: (result) => {
        this.scanResult = result;
        this.scanLoading = false;
      },
      error: (err) => {
        this.scanError = err?.error?.message || 'Erreur lors du scan OCR.';
        this.scanLoading = false;
      }
    });
  }

  closeScan() {
    this.showScanForm = false;
    this.scanResult = null;
    this.scanError = '';
  }
}
