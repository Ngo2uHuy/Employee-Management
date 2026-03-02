package com.luvina.la.dto;

import lombok.Data;

import java.util.List;

@Data
public class EmployeDTO {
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