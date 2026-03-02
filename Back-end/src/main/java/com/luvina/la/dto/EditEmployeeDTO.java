/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * EmployeeDTO.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.dto;

import lombok.Data;

import java.util.List;

/**
 * Request employee
 *
 * @author ng2uhuy
 */
@Data
public class EditEmployeeDTO {
    private String employeeId;
    private String employeeName;
    private String employeeBirthDate;
    private String employeeEmail;
    private String employeeTelephone;
    private String employeeNameKana;
    private String employeeLoginId;
    private String employeeLoginPassword;
    private String departmentId ;
    private List<CertificationByEmployeeDTO> certifications;
}
