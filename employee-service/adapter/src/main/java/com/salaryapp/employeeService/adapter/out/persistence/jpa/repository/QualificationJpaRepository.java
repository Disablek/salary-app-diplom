package com.salaryapp.employeeService.adapter.out.persistence.jpa.repository;

import com.salaryapp.employeeService.adapter.out.persistence.jpa.model.QualificationJpaEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface QualificationJpaRepository extends CrudRepository<QualificationJpaEntity, UUID> {
}
