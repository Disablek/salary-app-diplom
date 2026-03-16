package com.salaryapp.employeeService.adapter.out.persistence.jpa;

import com.salaryapp.employeeService.adapter.out.persistence.jpa.repository.EmployeeJpaRepository;
import com.salaryapp.employeeService.application.port.out.persistence.EmployeeRepositoryPort;
import com.salaryapp.employeeService.domain.model.Employee;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@AllArgsConstructor
public class JpaEmployeeAdapter implements EmployeeRepositoryPort {
    private EmployeeJpaRepository employeeJpaRepository;
    pr

    @Override
    public Optional<Employee> findById(UUID id) {
        return Optional.empty();
    }

    @Override
    public List<Employee> findAll() {
        return List.of();
    }

    @Override
    public Employee save(Employee employee) {
        return null;
    }

    @Override
    public Employee delete(UUID id) {
        return null;
    }
}
