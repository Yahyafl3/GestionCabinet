export interface Consultation {   // ← export obligatoire
  id?: number;
  date: string;
  diagnostic: string;
  traitment: string;
  notes: string;
  patientId: number;
  dentisteId: number;
  prescriptionId?: number;
  factureId?: number;
}
