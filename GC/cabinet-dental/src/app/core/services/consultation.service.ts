import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';

export interface Consultation {
  id?: number;
  date: string;
  diagnostic: string;
  traitment: string;
  notes: string;
  patientId: number;
  dentisteId: number;
}

@Injectable({ providedIn: 'root' })
export class ConsultationService {
  private url = `${environment.apiUrl}/consultations`;

  constructor(private http: HttpClient) {}

  getAll(): Observable<Consultation[]> {
    return this.http.get<Consultation[]>(this.url);
  }

  getById(id: number): Observable<Consultation> {
    return this.http.get<Consultation>(`${this.url}/${id}`);
  }

  create(c: Consultation): Observable<Consultation> {
    return this.http.post<Consultation>(this.url, c);
  }

  update(id: number, c: Consultation): Observable<Consultation> {
    return this.http.put<Consultation>(`${this.url}/${id}`, c);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}
