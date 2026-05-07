export interface Patient {
  id?: number;
  nom: string;
  prenom: string;
  cin: string;
  telephone: string;
  email: string;
  dateNaissance: string;
}

export interface Dentiste {
  id?: number;
  nom: string;
  prenom: string;
  specialite: string;
  telephone: string;
}

export interface RendezVous {
  id?: number;
  date: string;
  heure: string;
  motif: string;
  statut: string;
  patientId: number;
  assistanteId: number;
}

export interface Consultation {
  id?: number;
  date: string;
  diagnostic: string;
  traitment: string;  // ✅ même nom que Spring Boot
  notes: string;
  patientId: number;
  dentisteId: number;
}

export interface Facture {
  id?: number;
  date: string;
  montant: number;
  statut: string;
  consultationId: number;
}

export interface RendezVous {
  id?: number;
  date: string;
  heure: string;
  motif: string;
  statut: string;
  patientId: number;
  assistanteId: number;
}
