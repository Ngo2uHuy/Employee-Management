/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * DepartmentController.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.controller;

import com.luvina.la.dto.DepartmentDTO;
import com.luvina.la.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.*;

/**
 * Xử lý các api liên quan đến department
 *
 * @author ng2uhuy
 */
@Controller
@RequestMapping("/department")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    /**
     * Api lấy danh sách phòng ban
     *
     * @return response api phòng ban
     */
    @GetMapping("")
    public ResponseEntity<Map<String, Object>> getDepartments() {
        Map<String, Object> response = new HashMap<>();
        try {
            response.put("code", "200");
            List<Map<String, Object>> departments = new ArrayList<>();
            List<DepartmentDTO> departmentDTOs = departmentService.getDepartments();

            for (DepartmentDTO departmentDTO : departmentDTOs) {
                Map<String, Object> department = new HashMap<>();
                department.put("departmentId", departmentDTO.getDepartmentId());
                department.put("departmentName", departmentDTO.getDepartmentName());
                departments.add(department);
            }

            response.put("departments", departments);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("code", "500");

            Map<String, Object> errorMessage = new HashMap<>();
            errorMessage.put("code", "ER023");
            errorMessage.put("params", Collections.emptyList());

            response.put("message", errorMessage);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(response);
        }

    }

}
