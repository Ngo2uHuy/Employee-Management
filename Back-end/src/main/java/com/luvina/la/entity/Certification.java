/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * Certification.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.entity;

import lombok.*;

import javax.persistence.*;

/**
 * Lớp đại diện cho certification
 *
 * @author ng2uhuy
 */
@Entity
@Table(name = "certifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Certification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "certification_id")
    private Long certificationId;

    @Column(name = "certification_name", nullable = false, length = 50)
    private String certificationName;

    @Column(name = "certification_level", nullable = false)
    private Integer certificationLevel;

}