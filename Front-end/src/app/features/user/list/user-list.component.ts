import { Component, ElementRef, OnInit, ViewChild } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { AppConstants } from '../../../app-constants';
import { Employee } from '../../model/employee';
import { Department } from '../../model/department';
import { EmployeeListService } from 'src/app/features/service/employee-list.service';
import { DepartmentListService } from 'src/app/features/service/department-list.service';
import { FormBuilder, FormGroup } from '@angular/forms';
import { EmployeeResponse } from '../../api/employee-response';
import { DepartmentResponse } from '../../api/department-response';
import { Router } from '@angular/router';
import { EmployeeEditService } from '../../service/employee-edit.service';
import { DataService } from '../../service/data.service';
@Component({
  selector: 'app-user-list',
  templateUrl: './user-list.component.html',
  styleUrls: ['./user-list.component.css'],
})
export class UserListComponent implements OnInit {
  employees: Employee[] = [];
  departments: Department[] = [];

  searchEmployeeName: string="";
  searchDepartmentId: string="";
  ordEmployeeName: string = 'ASC';
  ordCertificationName: string = 'ASC';
  ordEndDate: string = 'ASC';

  currentPage = 1;
  pageSize = 20;
  totalItems = 0;
  totalPages = 0;
  totalItemsOnePage = 0;

  searchName:string="";

  showPagination: boolean = true;

  searchForm!: FormGroup;

  isProcessing = false;
  deleteError = '';
  searchError = '';

  constructor(
    public http: HttpClient,
    private employeeListService: EmployeeListService,
    private departmentList: DepartmentListService,
    private formBuilder: FormBuilder,
    private router: Router,
    private employeeEditService: EmployeeEditService,
    private dataService: DataService
  ) {}

  ngOnInit(): void {
    // test call api auto inject token to header
    this.http.post(AppConstants.BASE_URL_API + '/test-auth', null).subscribe({
      next: (response) => {
        console.log(response);
      },
      error: (error) => {
        console.log(error);
      },
      complete: () => {
        console.log('complete');
      },
    });
    this.searchForm = this.formBuilder.group({
      employeeName: [''],
      departmentId: [''],
    });

    this.loadData();
    this.departmentList
      .getDepartments()
      .subscribe((data: DepartmentResponse) => {
        this.departments = data.departments;
      });

      this.showPagination = this.totalItems <= 5;
  }
  search() {
    const nameValue: string = this.searchForm.get('employeeName')?.value || '';
    if (nameValue.length > 125) {
      this.searchError = '氏名は125文字以内で入力してください。';
      this.searchForm.get('employeeName')?.setValue(nameValue.slice(0, 125));
      return;
    } else {
      this.searchError = '';
    }
    this.searchEmployeeName = nameValue;
    this.searchDepartmentId = this.searchForm.get('departmentId')?.value;
    this.loadData();
  }
  onPageChange(page: number): void {
    this.currentPage = page;
    this.loadData();
  }
  loadData(): void {
    console.log(this.ordEndDate)
    console.log((this.currentPage - 1)*this.pageSize)
    console.log(this.pageSize)
    this.employeeListService
      .getEmployees(
        this.searchEmployeeName,
        this.searchDepartmentId,
        this.ordEmployeeName,
        this.ordCertificationName,
        this.ordEndDate,
        (this.currentPage - 1)*this.pageSize,
        this.pageSize
      )
      .subscribe((data: EmployeeResponse) => {
        this.employees = data.employees;
        this.totalItemsOnePage = data.employees.length;
        this.totalItems = data.totalRecords;
        this.totalPages = Math.ceil(data.totalRecords / this.pageSize);
      });
  }
  generateArray(n: number): number[] {
    return Array.from(Array(n).keys()).map((i) => i + 1);
  }
  sortEmployeeName(): void {
    this.ordEmployeeName = (this.ordEmployeeName === 'ASC') ? 'DESC' : 'ASC';
    this.loadData();
  }
  sortCertificationName(): void {
    this.ordCertificationName = (this.ordCertificationName === 'ASC') ? 'DESC' : 'ASC';
    this.loadData();
  }
  sortEndDate(): void {
    this.ordEndDate = (this.ordEndDate === 'ASC') ? 'DESC' : 'ASC';
    this.loadData();
  }
  // handleInputChange() {
  //   if (this.searchName.length > 125) {
  //     this.searchName = this.searchName.slice(0, 125);
  //   }
  // }
  // handleKeyDown(event: KeyboardEvent) {
  //   if (this.searchName.length >= 125) {
  //     event.preventDefault();
  //   }
  // }
  editEmployee(employeeId: number): void {
    this.isProcessing = true;
    this.employeeEditService.getEmployeeDetail(employeeId).subscribe({
      next: (detail) => {
        const certifications = detail.certifications && detail.certifications.length > 0
          ? detail.certifications[0]
          : null;

        const formData: any = {
          employeeId: detail.employeeId,
          employeeLoginId: detail.employeeLoginId,
          departmentId: detail.departmentId,
          employeeName: detail.employeeName,
          employeeNameKana: detail.employeeNameKana,
          employeeBirthDate: detail.employeeBirthDate,
          employeeEmail: detail.employeeEmail,
          employeeTelePhone: detail.employeeTelePhone,
          employeeLoginPassword: '',
          employeeLoginRePassword: '',
          certificationId: certifications ? certifications.certificationId : '',
          certificationStartDate: certifications ? certifications.certificationStartDate : '',
          certificationEndDate: certifications ? certifications.certificationEndDate : '',
          employeeCertificationScore: certifications ? certifications.employeeCertificationScore : '',
        };

        this.dataService.setEmployeInfo(formData);
        this.router.navigate(['/user/add-edit-user']);
      },
      error: () => {
        this.deleteError = '編集情報の取得に失敗しました。';
      },
      complete: () => {
        this.isProcessing = false;
      },
    });
  }

  deleteEmployee(employeeId: number): void {
    const confirmed = window.confirm('このユーザを削除してもよろしいですか？');
    if (!confirmed) {
      return;
    }
    this.isProcessing = true;
    this.deleteError = '';
    this.employeeEditService.deleteEmployee(employeeId).subscribe({
      next: (response) => {
        if (response && response.code === '200') {
          this.loadData();
        } else {
          this.deleteError = '削除に失敗しました。';
        }
      },
      error: () => {
        this.deleteError = 'システムエラーが発生しました。';
      },
      complete: () => {
        this.isProcessing = false;
      },
    });
  }
}
