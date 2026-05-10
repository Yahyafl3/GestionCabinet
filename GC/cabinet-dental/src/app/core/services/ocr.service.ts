import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';

export interface ScanCIN {
  id?: number;
  image: string;
  texteExtrait: string;
  patientId?: number;
  patientNom?: string;
  patientPrenom?: string;
  patientCin?: string;
}

@Injectable({ providedIn: 'root' })
export class OcrService {
  private url = `${environment.apiUrl}/ocr`;

  constructor(private http: HttpClient) {}

  // Scanner une CIN et lier au patient
  scanCIN(patientId: number, file: File): Observable<ScanCIN> {
    const formData = new FormData();
    formData.append('file', file);
    return this.http.post<ScanCIN>(`${this.url}/scan/${patientId}`, formData);
  }

  // Extraire le texte seulement (sans lier à un patient)
  extractText(file: File): Observable<string> {
    const formData = new FormData();
    formData.append('file', file);
    return this.http.post(`${this.url}/extract`, formData, { responseType: 'text' });
  }

  // Récupérer le scan d'un patient
  getScanByPatient(patientId: number): Observable<ScanCIN> {
    return this.http.get<ScanCIN>(`${this.url}/patient/${patientId}`);
  }
}
