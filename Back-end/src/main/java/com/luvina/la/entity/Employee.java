/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * Employee.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

/**
 * Lớp đại diện cho employee
 *
 * @author ng2uhuy
 */
@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "employeeCertifications")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long employeeId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "department_id")
    private Department department;

    @Column(name = "employee_name", nullable = false)
    private String employeeName;

    @Column(name = "employee_name_kana")
    private String employeeNameKana;

    @Column(name = "employee_birth_date")
    private Date employeeBirthDate;

    @Column(name = "employee_email", nullable = false)
    private String employeeEmail;

    @Column(name = "employee_telephone", length = 50)
    private String employeeTelephone;

    @Column(name = "employee_login_id", nullable = false)
    private String employeeLoginId;

    @Column(name = "employee_login_password", length = 100)
    private String employeeLoginPassword;

    @JsonIgnore
    @OneToMany(mappedBy = "employee",fetch=FetchType.EAGER, cascade = CascadeType.ALL)
    private List<EmployeeCertification> employeeCertifications = new ArrayList<>();

    public void addEmployeeCertification(EmployeeCertification employeeCertification) {
        employeeCertifications.add(employeeCertification);
        employeeCertification.setEmployee(this);
    }

    public void removeOrderItem(EmployeeCertification employeeCertification) {
        employeeCertifications.remove(employeeCertification);
        employeeCertification.setEmployee(null);
    }
}
