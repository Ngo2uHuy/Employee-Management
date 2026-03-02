/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * Department.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.entity;

import lombok.*;

import javax.persistence.*;

/**
 * Lớp đại diện cho deartment
 *
 * @author ng2uhuy
 */
@Entity
@Table(name = "departments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    private Long departmentId;

    @Column(name = "department_name", nullable = false, length = 50)
    private String departmentName;

}