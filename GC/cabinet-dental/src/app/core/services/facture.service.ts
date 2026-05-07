import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';

export interface Facture {
  id?: number;
  montant: number;
  date: string;
  statut: string;
  consultationId: number;
}

@Injectable({ providedIn: 'root' })
export class FactureService {
  private url = `${environment.apiUrl}/factures`;

  constructor(private http: HttpClient) {}

  getAll(): Observable<Facture[]> {
    return this.http.get<Facture[]>(this.url);
  }

  create(f: Facture): Observable<Facture> {
    return this.http.post<Facture>(this.url, f);
  }

  update(id: number, f: Facture): Observable<Facture> {
    return this.http.put<Facture>(`${this.url}/${id}/statut`, null, {
      params: { statut: f.statut }
    });
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}
