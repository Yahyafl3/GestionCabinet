import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NavbarComponent } from './navbar.component';
import { CalendrierService, Calendrier } from '../core/services/calendrier.service';
import { AuthService } from '../core/services/auth.service';

@Component({
  selector: 'app-calendrier',
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarComponent],
  templateUrl: './calendrier.component.html'
})
export class CalendrierComponent implements OnInit {
  creneaux: Calendrier[] = [];
  showForm = false;
  error = '';
  userId = 0;

  form: Calendrier = this.empty();

  constructor(
    private calendrierService: CalendrierService,
    public authService: AuthService
  ) {}

  get role(): string | null { return this.authService.getRole(); }

  ngOnInit() {
    // Pour la démo, l'utilisateur entre son ID manuellement
    // En production, on récupèrerait l'ID depuis le token
  }

  loadByDentiste() {
    if (!this.userId) return;
    this.calendrierService.getByDentiste(this.userId).subscribe({
      next: data => { this.creneaux = data; this.error = ''; },
      error: () => this.error = 'Aucun créneau trouvé pour ce dentiste.'
    });
  }

  loadByAssistante() {
    if (!this.userId) return;
    this.calendrierService.getByAssistante(this.userId).subscribe({
      next: data => { this.creneaux = data; this.error = ''; },
      error: () => this.error = 'Aucun créneau trouvé pour cette assistante.'
    });
  }

  load() {
    if (this.role === 'DENTISTE') this.loadByDentiste();
    else if (this.role === 'ASSISTANTE') this.loadByAssistante();
    else if (this.role === 'ADMIN') this.loadByDentiste(); // Admin peut voir par ID
  }

  empty(): Calendrier {
    return { date: '', heureDebut: '', heureFin: '', type: 'DISPONIBLE' };
  }

  openAdd() {
    this.form = this.empty();
    if (this.role === 'DENTISTE') this.form.dentisteId = this.userId || undefined;
    if (this.role === 'ASSISTANTE') this.form.assistanteId = this.userId || undefined;
    this.showForm = true;
    this.error = '';
  }

  save() {
    const payload = {
      ...this.form,
      heureDebut: this.form.heureDebut.length === 5 ? this.form.heureDebut + ':00' : this.form.heureDebut,
      heureFin: this.form.heureFin.length === 5 ? this.form.heureFin + ':00' : this.form.heureFin,
    };
    this.calendrierService.create(payload).subscribe({
      next: () => { this.load(); this.showForm = false; },
      error: err => this.error = err?.error?.message || 'Erreur lors de la création.'
    });
  }

  delete(id: number) {
    if (confirm('Supprimer ce créneau ?')) {
      this.calendrierService.delete(id).subscribe(() => this.load());
    }
  }
}
