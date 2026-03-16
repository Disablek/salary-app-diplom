package com.salaryapp.employeeService.application.port.out.persistence;

import com.salaryapp.employeeService.domain.model.Employee;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EmployeeRepositoryPort {
    Optional<Employee> findById(UUID id);

    List<Employee> findAll();

    Employee save(Employee employee);

    Employee delete(UUID id);
}
