/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * EmployeeRepository.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.repository;

import com.luvina.la.entity.Employee;

import java.util.List;
import java.util.Optional;

import com.luvina.la.entity.EmployeeCertification;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Xử lý thao tác với cơ sở dữ liệu
 *
 * @author ng2uhuy
 */
@Repository
public interface EmployeeRepository extends CrudRepository<Employee, Long> {
    /**
     * Lấy thông tin nhân viên theo mã
     *
     * @param employeeLoginId id của nhân viên
     * @return thông tin 1 nhân viên
     */
    Optional<Employee> findByEmployeeLoginId(String employeeLoginId);

    /**
     * lấy danh sách nhân viên
     *
     * @param employeeName         tên nhân viên
     * @param departmentId         mã phòng ban
     * @param ordEmployeeName      sắp xếp theo tên nhân viên
     * @param ordCertificationName sắp xếp theo tên chứng chỉ
     * @param ordEndDate           sắp xếp theo ngày hết hạn
     * @param offset               bắt đầu từ bản ghi
     * @param limit                số bản ghi lấy
     * @return danh sách thông tin các nhân viên
     */

//    e.employee_id, " +
//            " e.employee_name, " +
//            " e.employee_birth_date, " +
//            " d.department_name," +
//            " e.employee_email, " +
//            " e.employee_telephone, " +
//            " c.certification_name, " +
//            " ec.end_date, ec.score
    @Query(nativeQuery = true, value = "SELECT *  FROM employees e " +
            " JOIN departments d ON e.department_id = d.department_id " +
            " LEFT JOIN employees_certifications ec ON e.employee_id = ec.employee_id " +
            " LEFT JOIN certifications c ON ec.certification_id = c.certification_id " +
            " WHERE (:employeeName = '' OR e.employee_name LIKE CONCAT('%', :employeeName, '%')) " +
            " AND (:departmentId = '' OR e.department_id = :departmentId) " +
            " ORDER BY " +
            " CASE WHEN :ordEmployeeName = 'ASC' THEN e.employee_name END ASC," +
            " CASE WHEN :ordEmployeeName = 'DESC' THEN e.employee_name END DESC," +
            " CASE WHEN :ordCertificationName = 'ASC' THEN c.certification_name END ASC," +
            " CASE WHEN :ordCertificationName = 'DESC' THEN c.certification_name END DESC," +
            " CASE WHEN :ordEndDate = 'ASC' THEN ec.end_date END ASC," +
            " CASE WHEN :ordEndDate = 'DESC' THEN ec.end_date END DESC" +
            " LIMIT :limit OFFSET :offset")
    List<Employee> getEmployees(
            @Param("employeeName") String employeeName,
            @Param("departmentId") String departmentId,
            @Param("ordEmployeeName") String ordEmployeeName,
            @Param("ordCertificationName") String ordCertificationName,
            @Param("ordEndDate") String ordEndDate,
            @Param("offset") int offset,
            @Param("limit") int limit
    );

    /**
     * Lấy tổng số records danh sách nhân viên
     *
     * @return tổng số records danh sách nhân viên
     */
    @Query(nativeQuery = true, value = "SELECT COUNT(*) FROM employees e " +
            "WHERE (:employeeName = '' OR e.employee_name LIKE CONCAT('%', :employeeName, '%')) " +
            "AND (:departmentId = '' OR e.department_id = :departmentId) "
    )
    Long getTotalCount(String employeeName, String departmentId);

    /**
     * Lấy thông tin nhân viên theo loginId
     *
     * @param employeeLoginId loginId của nhân viên
     * @return thông tin nhân viên
     */
    Employee getEmployeeByEmployeeLoginId(String employeeLoginId);

    /**
     * Lấy thông tin nhân viên theo id
     *
     * @param employeeId id của nhân viên
     * @return thông tin nhân viên
     */
    Employee findByEmployeeId(Long employeeId);


}
