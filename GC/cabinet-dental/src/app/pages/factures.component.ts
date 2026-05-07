import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NavbarComponent } from './navbar.component';
import { FactureService, Facture } from '../core/services/facture.service';

@Component({
  selector: 'app-factures',
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarComponent],
  templateUrl: './factures.component.html'
})
export class FacturesComponent implements OnInit {
  factures: Facture[] = [];
  showForm = false;
  statuts = ['EN_ATTENTE', 'PAYEE', 'ANNULEE'];
  form: Facture = {
    montant: 0,
    date: '',
    statut: 'EN_ATTENTE',
    consultationId: 0
  };

  constructor(private factureService: FactureService) {}

  ngOnInit() { this.load(); }

  load() {
    this.factureService.getAll().subscribe(data => this.factures = data);
  }

  openAdd() {
    this.form = { montant: 0, date: '', statut: 'EN_ATTENTE', consultationId: 0 };
    this.showForm = true;
  }

  save() {
    this.factureService.create(this.form).subscribe(() => {
      this.load(); this.showForm = false;
    });
  }

  updateStatut(id: number, statut: string) {
    const facture = this.factures.find(f => f.id === id);
    if (facture) {
      facture.statut = statut;
      this.factureService.update(id, facture).subscribe(() => this.load());
    }
  }

  delete(id: number) {
    if (confirm('Supprimer cette facture ?')) {
      this.factureService.delete(id).subscribe(() => this.load());
    }
  }
}
