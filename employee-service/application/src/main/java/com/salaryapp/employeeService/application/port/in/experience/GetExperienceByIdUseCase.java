package com.salaryapp.employeeService.application.port.in.experience;

import com.salaryapp.employeeService.domain.model.Experience;

import java.util.UUID;

public interface GetExperienceByIdUseCase {
    Experience execute(UUID id);
}
