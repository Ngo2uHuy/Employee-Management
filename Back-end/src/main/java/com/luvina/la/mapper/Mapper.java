package com.luvina.la.mapper;

import com.luvina.la.dto.CertificationDTO;
import com.luvina.la.dto.DepartmentDTO;
import com.luvina.la.dto.EmployeeDTO;
import com.luvina.la.entity.Certification;
import com.luvina.la.entity.Department;
import com.luvina.la.entity.Employee;
import com.luvina.la.entity.EmployeeCertification;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class Mapper {
    /**
     * Chuyển từ employee sang employeeDTO
     * @param employee lớp Employee
     * @return lớp employeeDTO
     */
    public static EmployeeDTO employeeToEmployeeDTO(Employee employee) {
        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setEmployeeId(employee.getEmployeeId());
        employeeDTO.setEmployeeName(employee.getEmployeeName());
        employeeDTO.setEmployeeTelephone(employee.getEmployeeTelephone());
        employeeDTO.setEmployeeBirthDate(employee.getEmployeeBirthDate());
        employeeDTO.setDepartmentName(employee.getDepartment().getDepartmentName());
        employeeDTO.setEmployeeEmail(employee.getEmployeeEmail());
        EmployeeCertification employeeCertification = employee.getEmployeeCertifications().stream()
                .max(Comparator.comparing(EmployeeCertification::getStartDate))
                .orElse(null);
        if (employeeCertification != null) {
            employeeDTO.setCertificationName(employeeCertification.getCertification().getCertificationName());
            employeeDTO.setEndDate(employeeCertification.getEndDate());
            employeeDTO.setScore(employeeCertification.getScore());
        }
        return employeeDTO;
    }

    /**
     * Chuyển từ department sang departmentDTO
     * @param department lớp department
     * @return lớp departmentDTO
     */
    public static DepartmentDTO departmentToDepartmentDTO(Department department) {
        DepartmentDTO departmentDTO = new DepartmentDTO();
        departmentDTO.setDepartmentId(department.getDepartmentId());
        departmentDTO.setDepartmentName(department.getDepartmentName());
        return departmentDTO;
    }
    /**
     * Chuyển từ certification sang certificationDTO
     * @param certification lớp certification
     * @return lớp certificationDTO
     */
    public static CertificationDTO certificationToCertificationDTO(Certification certification) {
        CertificationDTO certificationDTO = new CertificationDTO();
        certificationDTO.setCertificationId(certification.getCertificationId());
        certificationDTO.setCertificationName(certification.getCertificationName());
        return certificationDTO;
    }
}
