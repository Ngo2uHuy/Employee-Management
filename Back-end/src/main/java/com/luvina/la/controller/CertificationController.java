/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * CertificationController.java, June 8, 2023 ng2uhuy
 */
package com.luvina.la.controller;

import com.luvina.la.dto.CertificationDTO;
import com.luvina.la.dto.DepartmentDTO;
import com.luvina.la.service.CertificationService;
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
 * Xử lý các api liên quan đến certification
 *
 * @author ng2uhuy
 */
@Controller
@RequestMapping("/certification")
@RequiredArgsConstructor
public class CertificationController {
    private final CertificationService certificationService;

    /**
     * Api lấy danh sách chứng chỉ
     * @return response api chứng chỉ
     */
    @GetMapping("")
    public ResponseEntity<Map<String, Object>> getCertifications() {
        Map<String, Object> response = new HashMap<>();
        try {
            response.put("code", "200");
            List<Map<String, Object>> certifications = new ArrayList<>();
            List<CertificationDTO> certificationDTOS = certificationService.getCertifications();

            for(CertificationDTO certificationDTO:certificationDTOS){
                Map<String, Object> certification = new HashMap<>();
                certification.put("certificationId", certificationDTO.getCertificationId());
                certification.put("certificationName", certificationDTO.getCertificationName());
                certifications.add(certification);
            }

            response.put("certifications", certifications);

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
