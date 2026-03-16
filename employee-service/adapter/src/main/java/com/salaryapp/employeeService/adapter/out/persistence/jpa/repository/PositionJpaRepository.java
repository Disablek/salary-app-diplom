package com.salaryapp.employeeService.adapter.out.persistence.jpa.repository;

import com.salaryapp.employeeService.adapter.out.persistence.jpa.model.PositionJpaEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface PositionJpaRepository extends CrudRepository<PositionJpaEntity, UUID> {
}
