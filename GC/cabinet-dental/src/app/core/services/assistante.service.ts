import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';

export interface Assistante {
  id?: number;
  nom: string;
  prenom: string;
  telephone: string;
}

@Injectable({ providedIn: 'root' })
export class AssistanteService {
  private url = `${environment.apiUrl}/assistantes`;
  constructor(private http: HttpClient) {}

  getAll(): Observable<Assistante[]> { return this.http.get<Assistante[]>(this.url); }
  getById(id: number): Observable<Assistante> { return this.http.get<Assistante>(`${this.url}/${id}`); }
  create(a: Assistante): Observable<Assistante> { return this.http.post<Assistante>(this.url, a); }
  update(id: number, a: Assistante): Observable<Assistante> { return this.http.put<Assistante>(`${this.url}/${id}`, a); }
  delete(id: number): Observable<void> { return this.http.delete<void>(`${this.url}/${id}`); }
}
