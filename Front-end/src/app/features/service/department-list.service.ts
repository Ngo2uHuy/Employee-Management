import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { DepartmentResponse } from '../api/department-response';

@Injectable({
  providedIn: 'root'
})
export class DepartmentListService {
  private url = "http://localhost:8085/";

  constructor(private http: HttpClient) { }

  // Get Departments - Read
  getDepartments(): Observable<DepartmentResponse>{
    return this.http.get<DepartmentResponse>(this.url+'department')
  }

}
