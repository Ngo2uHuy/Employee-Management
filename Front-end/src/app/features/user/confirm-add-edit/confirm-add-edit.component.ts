import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { DataService } from '../../service/data.service';
import { EmployeeEditService } from '../../service/employee-edit.service';

@Component({
  selector: 'app-confirm-add-edit',
  templateUrl: './confirm-add-edit.component.html',
  styleUrls: ['./confirm-add-edit.component.css']
})
export class ConfirmAddEditComponent implements OnInit {

  employData:any;
  department!:any;
  certification!:any;
  isSubmitting = false;
  errorMessage = '';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private dataService: DataService,
    private employeeEditService: EmployeeEditService
  ) { }


  ngOnInit(): void {
    this.employData=this.dataService.getEmployeInfo();
    this.department=this.dataService.getDepartments().find((emp) => emp.departmentId === this.dataService.getEmployeInfo().departmentId);
    this.certification=this.dataService.getCertifications().find((emp) => emp.certificationId === this.dataService.getEmployeInfo().certificationId);

  }

  onBack() {
    this.router.navigate(['/user/add-edit-user']);
  }

  onConfirm() {
    if (!this.employData) {
      return;
    }
    this.isSubmitting = true;
    this.errorMessage = '';

    const payload: any = {
      employeeId: this.employData.employeeId ? String(this.employData.employeeId) : null,
      employeeName: this.employData.employeeName,
      employeeBirthDate: this.employData.employeeBirthDate,
      employeeEmail: this.employData.employeeEmail,
      employeeTelephone: this.employData.employeeTelePhone,
      employeeNameKana: this.employData.employeeNameKana,
      employeeLoginId: this.employData.employeeLoginId,
      employeeLoginPassword: this.employData.employeeLoginPassword,
      departmentId: this.employData.departmentId,
      certifications: [
        {
          certificationId: this.employData.certificationId,
          certificationStartDate: this.employData.certificationStartDate,
          certificationEndDate: this.employData.certificationEndDate,
          employeeCertificationScore: this.employData.employeeCertificationScore,
        },
      ],
    };

    const request$ = payload.employeeId
      ? this.employeeEditService.updateEmployee(payload)
      : this.employeeEditService.createEmployee(payload);

    request$.subscribe({
      next: (response) => {
        if (response && response.code === '200') {
          this.router.navigate(['/user/list']);
        } else {
          this.errorMessage = '保存に失敗しました。';
        }
      },
      error: () => {
        this.errorMessage = 'システムエラーが発生しました。';
      },
      complete: () => {
        this.isSubmitting = false;
      },
    });
  }

}
