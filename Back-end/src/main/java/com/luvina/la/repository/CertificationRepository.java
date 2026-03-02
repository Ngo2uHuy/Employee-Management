/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * CertificationRepository.java, July 8, 2023 ng2uhuy
 */
package com.luvina.la.repository;

import com.luvina.la.entity.Certification;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

/**
 * Xử lý thao tác với cơ sở dữ liệu
 *
 * @author ng2uhuy
 */
@Repository
public interface CertificationRepository extends CrudRepository<Certification,Long> {

    /**
     * Lấy thông tin của chứng chỉ theo id
     *
     * @param id của chứng chỉ
     * @return thông tin của chứng chỉ
     */
    Certification findById(long id);
}
