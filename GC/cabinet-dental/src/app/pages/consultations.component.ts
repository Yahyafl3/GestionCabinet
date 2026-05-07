import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NavbarComponent } from './navbar.component';
import { ConsultationService, Consultation } from '../core/services/consultation.service';

@Component({
  selector: 'app-consultations',
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarComponent],
  templateUrl: './consultations.component.html'
})
export class ConsultationsComponent implements OnInit {
  consultations: Consultation[] = [];
  showForm = false;
  isEdit = false;
  form: Consultation = {
    date: '',
    diagnostic: '',
    traitment: '',
    notes: '',
    patientId: 0,
    dentisteId: 0
  };

  constructor(private consultationService: ConsultationService) {}

  ngOnInit() { this.load(); }

  load() {
    this.consultationService.getAll().subscribe(data => this.consultations = data);
  }

  openAdd() {
    this.isEdit = false;
    this.form = { date: '', diagnostic: '', traitment: '', notes: '', patientId: 0, dentisteId: 0 };
    this.showForm = true;
  }

  openEdit(c: Consultation) {
    this.isEdit = true;
    this.form = { ...c };
    this.showForm = true;
  }

  save() {
    if (this.isEdit && this.form.id) {
      this.consultationService.update(this.form.id, this.form).subscribe(() => {
        this.load(); this.showForm = false;
      });
    } else {
      this.consultationService.create(this.form).subscribe(() => {
        this.load(); this.showForm = false;
      });
    }
  }

  delete(id: number) {
    if (confirm('Supprimer cette consultation ?')) {
      this.consultationService.delete(id).subscribe(() => this.load());
    }
  }
}
