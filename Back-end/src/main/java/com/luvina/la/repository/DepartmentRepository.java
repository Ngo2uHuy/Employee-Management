/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * DepartmentRepository.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.repository;

import com.luvina.la.entity.Department;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
/**
 * Xử lý thao tác với cơ sở dữ liệu
 *
 * @author ng2uhuy
 */
@Repository
public interface DepartmentRepository extends CrudRepository<Department,Long> {

    /**
     * Lấy thông tin department theo id
     *
     * @param id của department
     * @return thông tin của department
     */
    Department findById(long id);
}
