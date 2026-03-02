/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * EmployeeService.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.service;

import com.luvina.la.dto.AddEmployeeDTO;
import com.luvina.la.dto.EditEmployeeDTO;
import com.luvina.la.dto.EmployeDTO;
import com.luvina.la.dto.EmployeeDTO;
import com.luvina.la.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Xử lý logic của employee
 *
 * @author ng2uhuy
 */
@Service
public interface EmployeeService {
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
    public List<EmployeeDTO> getEmployees(String employeeName, String departmentId,
                                          String ordEmployeeName, String ordCertificationName,
                                          String ordEndDate, String offset, String limit);

    /**
     * Lấy tổng số records danh sách nhân viên
     * @return tổng số records danh sách nhân viên
     */
    public Long getTotalEmployeeCount(String employeeName, String departmentId) ;

    /**
     * thêm mới nhân viên
     *
     * @param employeeDTO dữ liệu đầu vào của nhân viên đó
     * @return thông tin nhân viên đó
     */
    public Employee addEmployee(EmployeDTO employeeDTO);

    /**
     * Lấy thông tin nhân viên theo employeeLoginId
     *
     * @param employeeLoginId loginId của nhân viên
     * @return thông tin nhân viên
     */
    public Employee getEmployeeByEmployeeLoginId(String employeeLoginId);

    /**
     * Lấy thông tin nhân viên theo employeeId
     * @param employeeId id của nhân viên
     * @return thông tin nhân viên
     */
    public Employee findByEmployeeId(Long employeeId);

    /**
     * Xóa nhân viên và các chứng chỉ của nhân viên đó
     * @param employeeId id của nhân viên
     * @return true: xóa thành công / false: xóa thất bại
     */
    public boolean deleteEmployeeAndCertifications(Long employeeId);

    /**
     * Lấy id nhân viên theo login id
     * @param employeeLoginId login id của nhân viên
     * @return thông tin nhân viên
     */
    public Optional<Employee> findByEmployeeLoginId(String employeeLoginId);

    /**
     * Update nhân viên và các chứng chỉ của nhân viên đó nếu có
     *
     * @param employeeDTO thông tin đối tượng cần update
     * @return Employee đối tượng employee sau khi update
     */
    Employee updateEmployee(EmployeDTO employeeDTO);
}
