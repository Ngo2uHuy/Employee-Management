/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * DepartmentService.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.service;

import com.luvina.la.dto.CertificationDTO;
import com.luvina.la.dto.DepartmentDTO;
import com.luvina.la.entity.Certification;
import com.luvina.la.entity.Department;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Xử lý logic của certification
 *
 * @author ng2uhuy
 */
@Service
public interface CertificationService {

    /**
     * Lấy danh sách chứng chỉ
     *
     * @return danh sách phòng ban
     */
    public List<CertificationDTO> getCertifications();

    /**
     * Lấy thông tin của chứng chỉ theo id
     *
     * @param certificationId id của chứng chỉ
     * @return thông tin của chứng chỉ
     */
    public Certification getCertification(long certificationId);

}
