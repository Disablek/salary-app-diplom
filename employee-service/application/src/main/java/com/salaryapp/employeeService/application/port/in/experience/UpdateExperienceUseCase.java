package com.salaryapp.employeeService.application.port.in.experience;

import com.salaryapp.employeeService.domain.model.Experience;

import java.util.Optional;
import java.util.UUID;

public interface UpdateExperienceUseCase {
    Experience execute(UUID id, UpdateExperienceCommand command);

    record UpdateExperienceCommand(
            Optional<String> title
    ){}
}
