package com.salaryapp.employeeService.application.port.out.persistence;


import com.salaryapp.employeeService.domain.model.Experience;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ExperienceRepositoryPort {
    Experience save(Experience experience);

    Optional<Experience> findById(UUID id);

    List<Experience> findAll();

    void deleteById(UUID id);
}
