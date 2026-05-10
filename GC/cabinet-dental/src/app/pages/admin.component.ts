import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NavbarComponent } from './navbar.component';
import { DentisteService, Dentiste } from '../core/services/dentiste.service';
import { AssistanteService, Assistante } from '../core/services/assistante.service';

@Component({
  selector: 'app-admin',
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarComponent],
  templateUrl: './admin.component.html'
})
export class AdminComponent implements OnInit {
  // Onglet actif
  activeTab: 'dentistes' | 'assistantes' = 'dentistes';

  // Dentistes
  dentistes: Dentiste[] = [];
  showDentisteForm = false;
  isEditDentiste = false;
  dentisteForm: Dentiste = this.emptyDentiste();

  // Assistantes
  assistantes: Assistante[] = [];
  showAssistanteForm = false;
  isEditAssistante = false;
  assistanteForm: Assistante = this.emptyAssistante();

  error = '';

  constructor(
    private dentisteService: DentisteService,
    private assistanteService: AssistanteService
  ) {}

  ngOnInit() {
    this.loadDentistes();
    this.loadAssistantes();
  }

  // ── Dentistes ──────────────────────────────────────────────────

  emptyDentiste(): Dentiste { return { nom: '', prenom: '', specialite: '', telephone: '' }; }

  loadDentistes() {
    this.dentisteService.getAll().subscribe({ next: d => this.dentistes = d, error: () => {} });
  }

  openAddDentiste() {
    this.isEditDentiste = false;
    this.dentisteForm = this.emptyDentiste();
    this.showDentisteForm = true;
    this.error = '';
  }

  openEditDentiste(d: Dentiste) {
    this.isEditDentiste = true;
    this.dentisteForm = { ...d };
    this.showDentisteForm = true;
    this.error = '';
  }

  saveDentiste() {
    if (this.isEditDentiste && this.dentisteForm.id) {
      this.dentisteService.update(this.dentisteForm.id, this.dentisteForm).subscribe({
        next: () => { this.loadDentistes(); this.showDentisteForm = false; },
        error: err => this.error = err?.error?.message || 'Erreur.'
      });
    } else {
      this.dentisteService.create(this.dentisteForm).subscribe({
        next: () => { this.loadDentistes(); this.showDentisteForm = false; },
        error: err => this.error = err?.error?.message || 'Erreur.'
      });
    }
  }

  deleteDentiste(id: number) {
    if (confirm('Supprimer ce dentiste ?')) {
      this.dentisteService.delete(id).subscribe(() => this.loadDentistes());
    }
  }

  // ── Assistantes ────────────────────────────────────────────────

  emptyAssistante(): Assistante { return { nom: '', prenom: '', telephone: '' }; }

  loadAssistantes() {
    this.assistanteService.getAll().subscribe({ next: a => this.assistantes = a, error: () => {} });
  }

  openAddAssistante() {
    this.isEditAssistante = false;
    this.assistanteForm = this.emptyAssistante();
    this.showAssistanteForm = true;
    this.error = '';
  }

  openEditAssistante(a: Assistante) {
    this.isEditAssistante = true;
    this.assistanteForm = { ...a };
    this.showAssistanteForm = true;
    this.error = '';
  }

  saveAssistante() {
    if (this.isEditAssistante && this.assistanteForm.id) {
      this.assistanteService.update(this.assistanteForm.id, this.assistanteForm).subscribe({
        next: () => { this.loadAssistantes(); this.showAssistanteForm = false; },
        error: err => this.error = err?.error?.message || 'Erreur.'
      });
    } else {
      this.assistanteService.create(this.assistanteForm).subscribe({
        next: () => { this.loadAssistantes(); this.showAssistanteForm = false; },
        error: err => this.error = err?.error?.message || 'Erreur.'
      });
    }
  }

  deleteAssistante(id: number) {
    if (confirm('Supprimer cette assistante ?')) {
      this.assistanteService.delete(id).subscribe(() => this.loadAssistantes());
    }
  }
}
