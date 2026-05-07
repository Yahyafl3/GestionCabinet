import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Facture {
  id?: number;
  montant: number;
  date: string;          // ✅ date pas dateEmission
  statut: string;
  consultationId: number;
}

@Injectable({ providedIn: 'root' })
export class FactureService {
  private url = 'http://localhost:8080/api/factures';

  constructor(private http: HttpClient) {}

  getAll(): Observable<Facture[]> {
    return this.http.get<Facture[]>(this.url);
  }

  create(f: Facture): Observable<Facture> {
    return this.http.post<Facture>(this.url, f);
  }

  update(id: number, f: Facture): Observable<Facture> {
    return this.http.put<Facture>(`${this.url}/${id}`, f);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}
