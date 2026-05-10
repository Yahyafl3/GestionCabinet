import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';

export interface Prescription {
  id?: number;
  medicaments: string;
  dosage: string;
  duree: string;
  consultationId: number;
}

@Injectable({ providedIn: 'root' })
export class PrescriptionService {
  private url = `${environment.apiUrl}/prescriptions`;
  constructor(private http: HttpClient) {}

  getAll(): Observable<Prescription[]> { return this.http.get<Prescription[]>(this.url); }
  getById(id: number): Observable<Prescription> { return this.http.get<Prescription>(`${this.url}/${id}`); }
  getByConsultation(consultationId: number): Observable<Prescription> {
    return this.http.get<Prescription>(`${this.url}/consultation/${consultationId}`);
  }
  create(p: Prescription): Observable<Prescription> { return this.http.post<Prescription>(this.url, p); }
  update(id: number, p: Prescription): Observable<Prescription> { return this.http.put<Prescription>(`${this.url}/${id}`, p); }
  delete(id: number): Observable<void> { return this.http.delete<void>(`${this.url}/${id}`); }
}
