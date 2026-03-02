/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * DepartmentServiceImpl.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.service;

import com.luvina.la.dto.DepartmentDTO;
import com.luvina.la.mapper.Mapper;
import com.luvina.la.entity.Department;
import com.luvina.la.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Xử lý logic của department
 *
 * @author ng2uhuy
 */
@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService{
    private  final DepartmentRepository departmentRepository;


    /**
     * Lấy danh sách phòng ban
     *
     * @return danh sách phòng ban
     */
    @Override
    public List<DepartmentDTO> getDepartments() {
        List<Department> departments =(List<Department>) departmentRepository.findAll();
        return departments.stream()
                .map(Mapper::departmentToDepartmentDTO)
                .collect(Collectors.toList());
    }

    /**
     * Lấy thông tin department theo id
     *
     * @param departmentId id của department
     * @return thông tin của department
     */
    @Override
    public Department getDepartment(long departmentId) {
        return departmentRepository.findById(departmentId);
    }

}
