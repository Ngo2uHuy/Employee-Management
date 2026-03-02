import { Component, OnInit } from '@angular/core';
import { Department } from '../../model/department';
import { DepartmentListService } from '../../service/department-list.service';
import { DepartmentResponse } from '../../api/department-response';
import { Certification } from '../../model/certification';
import { CertificationListService } from '../../service/certification-list.service';
import { CertificationResponse } from '../../api/certification-response';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { DataService } from '../../service/data.service';

@Component({
  selector: 'app-add-edit-user',
  templateUrl: './add-edit-user.component.html',
  styleUrls: ['./add-edit-user.component.css'],
})
export class AddEditUserComponent implements OnInit {
  departments: Department[] = [];
  certifications: Certification[] = [];
  employeeForm!: FormGroup;
  employData: any;

  constructor(
    private departmentList: DepartmentListService,
    private certificationList: CertificationListService,
    private formBuilder: FormBuilder,
    private router: Router,
    private route: ActivatedRoute,
    private dataService: DataService
  ) {}

  ngOnInit(): void {
    this.employData = this.dataService.getEmployeInfo();
    this.departmentList
      .getDepartments()
      .subscribe((data: DepartmentResponse) => {
        this.departments = data.departments;
        this.dataService.setDepartments(data.departments);
      });

    this.dataService.setDepartments(this.departments);

    this.certificationList
      .getCertifications()
      .subscribe((data: CertificationResponse) => {
        this.certifications = data.certifications;
        this.dataService.setCertifications(data.certifications);
      });


    this.employeeForm = this.formBuilder.group({
      employeeId: [''],
      employeeLoginId: ['', Validators.required],
      departmentId: ['', Validators.required],
      employeeName: ['', Validators.required],
      employeeNameKana: ['', Validators.required],
      employeeBirthDate: ['', Validators.required],
      employeeEmail: ['', Validators.required],
      employeeTelePhone: ['', Validators.required],
      employeeLoginPassword: ['', Validators.required],
      employeeLoginRePassword: ['', Validators.required],
      certificationId: ['', Validators.required],
      certificationStartDate: ['', Validators.required],
      certificationEndDate: ['', Validators.required],
      employeeCertificationScore: ['', Validators.required],
    });

    if (this.employData) {
      this.employeeForm.patchValue(this.employData);
    }
    console.log(this.employeeForm.value);
  }

  onSubmit() {
    if (this.employeeForm.invalid) {
      console.log('error');
      return;
    }
    const newData = this.employeeForm.value;
    console.log(newData);
    this.dataService.setEmployeInfo(newData);
    this.router.navigate(['/user/confirm-add-edit']);
  }
}
