/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * EmployeeCertificationRepository.java, August 8, 2023 ng2uhuy
 */
package com.luvina.la.repository;

import com.luvina.la.entity.Employee;
import com.luvina.la.entity.EmployeeCertification;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Xử lý thao tác với cơ sở dữ liệu
 *
 * @author ng2uhuy
 */
@Repository
public interface EmployeeCertificationRepository extends CrudRepository<EmployeeCertification,Long> {
    List<EmployeeCertification> findAllByEmployee(Employee employee);
}
