import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';

export interface Dentiste {
  id?: number;
  nom: string;
  prenom: string;
  specialite: string;
  telephone: string;
}

@Injectable({ providedIn: 'root' })
export class DentisteService {
  private url = `${environment.apiUrl}/dentistes`;
  constructor(private http: HttpClient) {}

  getAll(): Observable<Dentiste[]> { return this.http.get<Dentiste[]>(this.url); }
  getById(id: number): Observable<Dentiste> { return this.http.get<Dentiste>(`${this.url}/${id}`); }
  create(d: Dentiste): Observable<Dentiste> { return this.http.post<Dentiste>(this.url, d); }
  update(id: number, d: Dentiste): Observable<Dentiste> { return this.http.put<Dentiste>(`${this.url}/${id}`, d); }
  delete(id: number): Observable<void> { return this.http.delete<void>(`${this.url}/${id}`); }
}
