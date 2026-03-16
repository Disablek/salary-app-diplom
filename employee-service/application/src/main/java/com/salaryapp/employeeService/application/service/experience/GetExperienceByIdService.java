package com.salaryapp.employeeService.application.service.experience;

import com.salaryapp.employeeService.application.port.in.experience.GetExperienceByIdUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.ExperienceRepositoryPort;
import com.salaryapp.employeeService.domain.exception.experience.ExperienceNotFoundException;
import com.salaryapp.employeeService.domain.model.Experience;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class GetExperienceByIdService implements GetExperienceByIdUseCase {
    private final ExperienceRepositoryPort experienceRepositoryPort;

    @Override
    public Experience execute(UUID id) {
        return experienceRepositoryPort.findById(id).orElseThrow(
                () -> new ExperienceNotFoundException("Experience not found with id " + id)
        );
    }
}
