/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * DepartmentServiceImpl.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.service;

import com.luvina.la.dto.CertificationDTO;
import com.luvina.la.entity.Certification;
import com.luvina.la.mapper.Mapper;
import com.luvina.la.repository.CertificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Xử lý logic của certification
 *
 * @author ng2uhuy
 */
@Service
@RequiredArgsConstructor
public class CertificationServiceImpl implements CertificationService{
    private  final CertificationRepository certificationRepository;

    /**
     * Lấy danh sách chứng chỉ
     *
     * @return danh sách chứng chỉ
     */
    @Override
    public List<CertificationDTO> getCertifications() {
        List<Certification> certifications =(List<Certification>) certificationRepository.findAll();

        return certifications.stream()
                .map(Mapper::certificationToCertificationDTO)
                .collect(Collectors.toList());
    }

    /**
     * Lấy thông tin của chứng chỉ theo id
     *
     * @param certificationId id của chứng chỉ
     * @return thông tin của chứng chỉ
     */
    @Override
    public Certification getCertification(long certificationId) {
        return certificationRepository.findById(certificationId);
    }

}
