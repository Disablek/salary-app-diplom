package com.salaryapp.employeeService.application.port.out.persistence;

import com.salaryapp.employeeService.domain.model.Qualification;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface QualificationRepositoryPort {
    Qualification save(Qualification qualification);

    Optional<Qualification> findById(UUID id);

    List<Qualification> findAll();

    void deleteById(UUID id);
}
