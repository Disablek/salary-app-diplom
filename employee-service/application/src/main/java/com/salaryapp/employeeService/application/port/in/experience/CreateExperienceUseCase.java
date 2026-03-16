package com.salaryapp.employeeService.application.port.in.experience;

import com.salaryapp.employeeService.domain.model.Experience;

public interface CreateExperienceUseCase {
    Experience execute(Experience experience);
}
