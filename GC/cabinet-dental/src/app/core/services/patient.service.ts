import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Patient {
  id?: number;
  nom: string;
  prenom: string;
  cin: string;        // ✅ cin pas adresse
  telephone: string;
  email: string;
  dateNaissance: string;
}

@Injectable({ providedIn: 'root' })
export class PatientService {
  private url = 'http://localhost:8080/api/patients';

  constructor(private http: HttpClient) {}

  getAll(): Observable<Patient[]> {
    return this.http.get<Patient[]>(this.url);
  }

  getById(id: number): Observable<Patient> {
    return this.http.get<Patient>(`${this.url}/${id}`);
  }

  create(p: Patient): Observable<Patient> {
    return this.http.post<Patient>(this.url, p);
  }

  update(id: number, p: Patient): Observable<Patient> {
    return this.http.put<Patient>(`${this.url}/${id}`, p);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}
