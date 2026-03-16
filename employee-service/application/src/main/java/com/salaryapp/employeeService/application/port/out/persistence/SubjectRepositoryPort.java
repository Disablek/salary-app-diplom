package com.salaryapp.employeeService.application.port.out.persistence;

import com.salaryapp.employeeService.domain.model.Subject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SubjectRepositoryPort {
    Subject save(Subject subject);

    Optional<Subject> findById(UUID id);

    List<Subject> findAll();

    void deleteById(UUID id);
}
