/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * DepartmentService.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.service;

import com.luvina.la.dto.DepartmentDTO;
import com.luvina.la.entity.Department;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Xử lý logic của department
 *
 * @author ng2uhuy
 */
@Service
public interface DepartmentService {

    /**
     * Lấy danh sách phòng ban
     *
     * @return danh sách phòng ban
     */
    public List<DepartmentDTO> getDepartments();

    /**
     * Lấy thông tin department theo id
     *
     * @param departmentId id của department
     * @return thông tin của department
     */
    public Department getDepartment(long departmentId);
}
