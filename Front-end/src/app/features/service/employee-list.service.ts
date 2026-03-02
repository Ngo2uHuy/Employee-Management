import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { EmployeeResponse } from '../api/employee-response';

@Injectable({
  providedIn: 'root',
})
export class EmployeeListService {
  private url = 'http://localhost:8085';

  constructor(private http: HttpClient) {}

  // Get Employees - Read
  getEmployees(
    employeeName: string,
    departmentId: string,
    ordEmployeeName: string,
    ordCertificationName: string,
    ordEndDate: string,
    offset: number,
    limit: number
  ): Observable<EmployeeResponse> {
    const params = new HttpParams()
      .set('employee_name', employeeName)
      .set('department_id', departmentId)
      .set('ord_employee_name', ordEmployeeName)
      .set('ord_certification_name', ordCertificationName)
      .set('ord_end_date', ordEndDate)
      .set('offset', offset)
      .set('limit', String(limit));
    return this.http.get<EmployeeResponse>(`${this.url}/employee`, {
      params,
    });
  }
}
