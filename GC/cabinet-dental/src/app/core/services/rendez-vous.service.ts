import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface RendezVous {
  id?: number;
  date: string;         // ✅ date pas dateHeure
  heure: string;        // ✅ heure séparé
  motif: string;
  statut: string;
  patientId: number;
  assistanteId: number; // ✅ ajouté
}

@Injectable({ providedIn: 'root' })
export class RendezVousService {
  private url = 'http://localhost:8080/api/rendezvous';

  constructor(private http: HttpClient) {}

  getAll(): Observable<RendezVous[]> {
    return this.http.get<RendezVous[]>(this.url);
  }

  getByPatient(id: number): Observable<RendezVous[]> {
    return this.http.get<RendezVous[]>(`${this.url}/patient/${id}`);
  }

  create(r: RendezVous): Observable<RendezVous> {
    return this.http.post<RendezVous>(this.url, r);
  }

  update(id: number, r: RendezVous): Observable<RendezVous> {
    return this.http.put<RendezVous>(`${this.url}/${id}`, r);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}
