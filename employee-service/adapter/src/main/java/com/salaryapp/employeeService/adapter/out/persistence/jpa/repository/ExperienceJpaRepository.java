package com.salaryapp.employeeService.adapter.out.persistence.jpa.repository;

import com.salaryapp.employeeService.adapter.out.persistence.jpa.model.ExperienceJpaEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface ExperienceJpaRepository extends CrudRepository<ExperienceJpaEntity, UUID> {
}
