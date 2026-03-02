/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * EmployeeServiceImpl.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.service;

import com.luvina.la.dto.*;
import com.luvina.la.entity.Certification;
import com.luvina.la.entity.Department;
import com.luvina.la.entity.Employee;
import com.luvina.la.entity.EmployeeCertification;
import com.luvina.la.function.FunctionUtils;
import com.luvina.la.mapper.Mapper;
import com.luvina.la.repository.CertificationRepository;
import com.luvina.la.repository.DepartmentRepository;
import com.luvina.la.repository.EmployeeCertificationRepository;
import com.luvina.la.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Xử lý logic của employee
 *
 * @author ng2uhuy
 */
@Service
@Transactional
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final CertificationRepository certificationRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeCertificationRepository employeeCertificationRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Lấy danh sách nhân viên
     *
     * @param employeeName         Tên nhân viên
     * @param departmentId         Id phòng ban
     * @param ordEmployeeName      Sắp xếp theo tên nhân viên
     * @param ordCertificationName Sắp xếp theo tên chứng chỉ
     * @param ordEndDate           Sắp xếp theo ngày kết thúc hiệu lực chứng chỉ
     * @param offset               Vị trí bắt đầu get records
     * @param limit                Giới hạn số records get
     * @return danh sách sách nhân viên
     */
    @Override
    public List<EmployeeDTO> getEmployees(String employeeName, String departmentId,
                                          String ordEmployeeName, String ordCertificationName,
                                          String ordEndDate, String offset, String limit) {
        //chuyển đổi ký tự đặc biệt, cần xử lý URLEncoder.encode(input, "UTF-8"); bên frontend
        employeeName = employeeName.replace("%", "\\%");
        employeeName = employeeName.replace("_", "\\_");
        employeeName = employeeName.replace("/", "\\/");
        employeeName = employeeName.replace(";", "\\;");

        List<Employee> employees = (List<Employee>) employeeRepository.getEmployees(employeeName, departmentId,
                ordEmployeeName, ordCertificationName, ordEndDate, Integer.parseInt(offset), Integer.parseInt(limit));
        return employees.stream()
                .map(Mapper::employeeToEmployeeDTO)
                .collect(Collectors.toList());
    }

    /**
     * Lấy tổng số records danh sách nhân viên
     *
     * @return tổng số records danh sách nhân viên
     */
    @Override
    public Long getTotalEmployeeCount(String employeeName, String departmentId) {
        return employeeRepository.getTotalCount(employeeName, departmentId);
    }

    /**
     * thêm mới nhân viên
     *
     * @param employeeDTO dữ liệu đầu vào của nhân viên đó
     * @return thông tin nhân viên đó
     */

    @Override
    public Employee addEmployee(EmployeDTO employeeDTO) {

        Employee employee = new Employee();
        employee.setEmployeeName(employeeDTO.getEmployeeName());
        employee.setEmployeeBirthDate(FunctionUtils.StringToDate(employeeDTO.getEmployeeBirthDate()));
        employee.setEmployeeEmail(employeeDTO.getEmployeeEmail());
        employee.setEmployeeTelephone(employeeDTO.getEmployeeTelephone());
        employee.setEmployeeNameKana(employeeDTO.getEmployeeNameKana());
        employee.setEmployeeLoginId(employeeDTO.getEmployeeLoginId());
        employee.setEmployeeLoginPassword(passwordEncoder.encode(employeeDTO.getEmployeeLoginPassword()));
        employee.setDepartment(departmentRepository.findById(Long.parseLong(employeeDTO.getDepartmentId())));
        employeeRepository.save(employee);
        //Nếu có chứng chỉ thì add vào database
        if (employeeDTO.getCertifications() != null) {
            List<EmployeeCertification> employeeCertifications = new ArrayList<>();
            for (CertificationByEmployeeDTO certificationDTO : employeeDTO.getCertifications()) {
                EmployeeCertification employeeCertification = new EmployeeCertification();
                employeeCertification.setStartDate(
                        FunctionUtils.StringToDate(certificationDTO.getCertificationStartDate()));
                employeeCertification.setEndDate(
                        FunctionUtils.StringToDate(certificationDTO.getCertificationEndDate()));
                employeeCertification.setScore(BigDecimal.valueOf(Double.parseDouble(
                        certificationDTO.getEmployeeCertificationScore())));
                Certification certification = certificationRepository.findById(Long.parseLong(
                        certificationDTO.getCertificationId()));
                employeeCertification.setCertification(certification);
                employeeCertification.setEmployee(employee);
                employeeCertifications.add(employeeCertification);
            }
            employee.setEmployeeCertifications(employeeCertifications);
        }
        return employeeRepository.save(employee);

    }

    /**
     * Lấy thông tin nhân viên theo employeeLoginId
     *
     * @param employeeLoginId loginId của nhân viên
     * @return thông tin nhân viên
     */
    @Override
    public Employee getEmployeeByEmployeeLoginId(String employeeLoginId) {
        return employeeRepository.getEmployeeByEmployeeLoginId(employeeLoginId);
    }

    /**
     * Lấy thông tin nhân viên theo id
     *
     * @param employeeId id của nhân viên
     * @return thông tin nhân viên
     */
    @Override
    public Employee findByEmployeeId(Long employeeId) {
        Employee employee = employeeRepository.findByEmployeeId(employeeId);
        return employee;
    }

    /**
     * Xóa nhân viên và các chứng chỉ của nhân viên đó
     *
     * @param employeeId id của nhân viên
     * @return true: xóa thành công / false: xóa thất bại
     */
    @Override
    public boolean deleteEmployeeAndCertifications(Long employeeId) {
        Employee employee=employeeRepository.findByEmployeeId(employeeId);
        if(employee==null){
            return false;
        }
        List<EmployeeCertification> certifications = employeeCertificationRepository.findAllByEmployee(employee
        );
        for (EmployeeCertification certification : certifications) {
            employeeCertificationRepository.delete(certification);
        }
        employee.getEmployeeCertifications().clear();
        employeeRepository.delete(employee);
        return true;
    }

    /**
     * Lấy id nhân viên theo login id
     *
     * @param employeeLoginId login id của nhân viên
     * @return thông tin nhân viên
     */
    public Optional<Employee> findByEmployeeLoginId(String employeeLoginId) {
        return employeeRepository.findByEmployeeLoginId(employeeLoginId);
    }

    /**
     * Update nhân viên và các chứng chỉ của nhân viên đó nếu có
     *
     * @param employeeDTO thông tin đối tượng cần update
     * @return Employee đối tượng employee sau khi update
     */
    @Override
    public Employee updateEmployee(EmployeDTO employeeDTO) {
        Employee employee = employeeRepository.findById(Long.valueOf(employeeDTO.getEmployeeId()))
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with id: " +
                        Long.valueOf(employeeDTO.getEmployeeId())));

        // Update employee details
        employee.setEmployeeName(employeeDTO.getEmployeeName());
        employee.setEmployeeBirthDate(FunctionUtils.StringToDate(employeeDTO.getEmployeeBirthDate()));
        employee.setEmployeeEmail(employeeDTO.getEmployeeEmail());
        employee.setEmployeeTelephone(employeeDTO.getEmployeeTelephone());
        employee.setEmployeeNameKana(employeeDTO.getEmployeeNameKana());
        employee.setEmployeeLoginId(employeeDTO.getEmployeeLoginId());
        if (!employeeDTO.getEmployeeLoginPassword().equals(""))
            employee.setEmployeeLoginPassword(passwordEncoder.encode(employeeDTO.getEmployeeLoginPassword()));  

        // Update department
        Department department = new Department();
        department.setDepartmentId(Long.valueOf(employeeDTO.getDepartmentId()));
        employee.setDepartment(department);

        //Delete old certifications
        List<EmployeeCertification> oldCertifications = employee.getEmployeeCertifications();
        for (EmployeeCertification oldCertification : oldCertifications) {
            employeeCertificationRepository.delete(oldCertification);
        }
        employee.getEmployeeCertifications().clear();


        employeeRepository.save(employee);

        //Nếu có chứng chỉ thì update vào database
        if (employeeDTO.getCertifications() != null) {
            List<EmployeeCertification> employeeCertifications = new ArrayList<>();
            for (CertificationByEmployeeDTO certificationDTO : employeeDTO.getCertifications()) {
                EmployeeCertification employeeCertification = new EmployeeCertification();
                employeeCertification.setStartDate(
                        FunctionUtils.StringToDate(certificationDTO.getCertificationStartDate()));
                employeeCertification.setEndDate(
                        FunctionUtils.StringToDate(certificationDTO.getCertificationEndDate()));
                employeeCertification.setScore(BigDecimal.valueOf(Double.parseDouble(
                        certificationDTO.getEmployeeCertificationScore())));
                Certification certification = certificationRepository.findById(Long.parseLong(
                        certificationDTO.getCertificationId()));
                employeeCertification.setCertification(certification);
                employeeCertification.setEmployee(employee);
                employeeCertifications.add(employeeCertification);
            }
            employee.setEmployeeCertifications(employeeCertifications);
        }
        return employeeRepository.save(employee);
    }
}
