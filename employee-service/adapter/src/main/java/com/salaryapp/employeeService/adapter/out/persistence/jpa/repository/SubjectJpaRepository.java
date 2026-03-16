package com.salaryapp.employeeService.adapter.out.persistence.jpa.repository;

import com.salaryapp.employeeService.adapter.out.persistence.jpa.model.SubjectJpaEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface SubjectJpaRepository extends CrudRepository<SubjectJpaEntity, UUID> {
}
