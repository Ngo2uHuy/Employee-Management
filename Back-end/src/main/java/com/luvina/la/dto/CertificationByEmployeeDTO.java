/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * CertificationDTO.java, July 8, 2023 ng2uhuy
 */
package com.luvina.la.dto;

import lombok.Data;

/**
 * Response certification của employee
 *
 * @author ng2uhuy
 */
@Data
public class CertificationByEmployeeDTO {
    private String certificationId;
    private String certificationStartDate;
    private String certificationEndDate;
    private String employeeCertificationScore;

}
