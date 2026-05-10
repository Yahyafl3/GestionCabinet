import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';

export interface Calendrier {
  id?: number;
  date: string;
  heureDebut: string;
  heureFin: string;
  type: string;
  dentisteId?: number;
  assistanteId?: number;
}

@Injectable({ providedIn: 'root' })
export class CalendrierService {
  private url = `${environment.apiUrl}/calendrier`;
  constructor(private http: HttpClient) {}

  getByDentiste(dentisteId: number): Observable<Calendrier[]> {
    return this.http.get<Calendrier[]>(`${this.url}/dentiste/${dentisteId}`);
  }
  getByAssistante(assistanteId: number): Observable<Calendrier[]> {
    return this.http.get<Calendrier[]>(`${this.url}/assistante/${assistanteId}`);
  }
  create(c: Calendrier): Observable<Calendrier> { return this.http.post<Calendrier>(this.url, c); }
  delete(id: number): Observable<void> { return this.http.delete<void>(`${this.url}/${id}`); }
}
