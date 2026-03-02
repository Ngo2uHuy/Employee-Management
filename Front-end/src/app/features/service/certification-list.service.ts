import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { CertificationResponse } from '../api/certification-response';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class CertificationListService {
  private url = "http://localhost:8085/";

  constructor(private http: HttpClient) { }

  // Get Certifications - Read
  getCertifications(): Observable<CertificationResponse>{
    return this.http.get<CertificationResponse>(this.url+'certification')
  }

}
