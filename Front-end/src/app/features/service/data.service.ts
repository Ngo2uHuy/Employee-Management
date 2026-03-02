import { Injectable } from '@angular/core';
import { Department } from '../model/department';
import { Certification } from '../model/certification';

@Injectable({
  providedIn: 'root'
})
export class DataService {
  private employeInfo: any;
  private departments!:Department[];
  private certifications!:Certification[];
  private searchName!:string;
  private searchDepartment!:number;

  setEmployeInfo(employeInfo: any) {
    this.employeInfo = employeInfo;
  }

  getEmployeInfo() {
    return this.employeInfo;
  }

  setDepartments(departments: Department[]) {
    this.departments = departments;
  }

  getDepartments() {
    return this.departments;
  }
  setCertifications(certifications: Certification[]) {
    this.certifications = certifications;
  }

  getCertifications() {
    return this.certifications;
  }
}
