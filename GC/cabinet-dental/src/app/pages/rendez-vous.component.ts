import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NavbarComponent } from './navbar.component';
import { RendezVousService, RendezVous } from '../core/services/rendez-vous.service';

@Component({
  selector: 'app-rendez-vous',
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarComponent],
  templateUrl: './rendez-vous.component.html'
})
export class RendezVousComponent implements OnInit {
  rendezVousList: RendezVous[] = [];
  showForm = false;
  isEdit = false;
  statuts = ['PLANIFIE', 'ANNULE', 'TERMINE'];
  form: RendezVous = {
    date: '',
    heure: '',
    motif: '',
    statut: 'PLANIFIE',
    patientId: 0,
    assistanteId: 0
  };

  constructor(private rendezVousService: RendezVousService) {}

  ngOnInit() { this.load(); }

  load() {
    this.rendezVousService.getAll().subscribe(data => this.rendezVousList = data);
  }

  openAdd() {
    this.isEdit = false;
    this.form = { date: '', heure: '', motif: '', statut: 'PLANIFIE', patientId: 0, assistanteId: 0 };
    this.showForm = true;
  }

  openEdit(r: RendezVous) {
    this.isEdit = true;
    this.form = { ...r };
    this.showForm = true;
  }

  save() {
    if (this.isEdit && this.form.id) {
      this.rendezVousService.update(this.form.id, this.form).subscribe(() => {
        this.load(); this.showForm = false;
      });
    } else {
      this.rendezVousService.create(this.form).subscribe(() => {
        this.load(); this.showForm = false;
      });
    }
  }

  delete(id: number) {
    if (confirm('Supprimer ce rendez-vous ?')) {
      this.rendezVousService.delete(id).subscribe(() => this.load());
    }
  }
}
