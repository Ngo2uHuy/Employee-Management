/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * EmployeeDTO.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.dto;

import javax.persistence.Column;
import javax.persistence.Id;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;
/**
 * Response của employee
 *
 * @author ng2uhuy
 */
@Data
public class EmployeeDTO  {

    private Long employeeId;
    private String employeeName;
    private Date employeeBirthDate;
    private String departmentName;
    private String employeeEmail;
    private String employeeTelephone;
    private String certificationName;
    private Date endDate;
    private BigDecimal score;
}
