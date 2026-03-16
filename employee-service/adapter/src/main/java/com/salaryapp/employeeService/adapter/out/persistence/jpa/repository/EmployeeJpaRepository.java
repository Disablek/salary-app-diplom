package com.salaryapp.employeeService.adapter.out.persistence.jpa.repository;

import com.salaryapp.employeeService.adapter.out.persistence.jpa.model.EmployeeJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EmployeeJpaRepository extends JpaRepository<EmployeeJpaEntity, UUID> {
}
