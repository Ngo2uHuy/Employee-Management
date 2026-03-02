/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * EmployeeCertification.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.entity;

import lombok.*;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author ng2uhuy
 */
@Entity
@Table(name = "employees_certifications")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeCertification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_certification_id")
    private Long employeeCertificationId;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "certification_id")
    private Certification certification;

    @Column(name = "start_date",nullable = false)
    private Date startDate;

    @Column(name = "end_date",nullable = false)
    private Date endDate;

    @Column(name = "score",nullable = false)
    private BigDecimal score;

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}