import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class EmployeeEditService {
  private url = 'http://localhost:8085';

  constructor(private http: HttpClient) {}

  createEmployee(payload: any): Observable<any> {
    return this.http.post<any>(`${this.url}/employee`, payload);
  }

  updateEmployee(payload: any): Observable<any> {
    return this.http.put<any>(`${this.url}/employee`, payload);
  }

  getEmployeeDetail(employeeId: number | string): Observable<any> {
    return this.http.get<any>(`${this.url}/employee/detail/${employeeId}`);
  }

  deleteEmployee(employeeId: number | string): Observable<any> {
    return this.http.delete<any>(`${this.url}/employee/${employeeId}`);
  }
}

