package com.salaryapp.employeeService.application.port.in.experience;


import java.util.UUID;

public interface DeleteExperienceUseCase {
    void execute(UUID id);
}
