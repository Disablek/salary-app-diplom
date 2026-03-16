package com.salaryapp.employeeService.application.service.experience;

import com.salaryapp.employeeService.application.port.in.experience.CreateExperienceUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.ExperienceRepositoryPort;
import com.salaryapp.employeeService.domain.model.Experience;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CreateExperienceService implements CreateExperienceUseCase {
    private final ExperienceRepositoryPort experienceRepositoryPort;

    @Override
    public Experience execute(Experience experience) {
        return experienceRepositoryPort.save(experience);
    }
}
