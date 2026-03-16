package com.salaryapp.employeeService.application.service.experience;

import com.salaryapp.employeeService.application.port.in.experience.DeleteExperienceUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.ExperienceRepositoryPort;
import com.salaryapp.employeeService.domain.exception.experience.ExperienceNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class DeleteExperienceService implements DeleteExperienceUseCase {
    private final ExperienceRepositoryPort experienceRepositoryPort;

    @Override
    public void execute(UUID id) throws ExperienceNotFoundException {
        experienceRepositoryPort.findById(id)
                .orElseThrow(
                        () -> new ExperienceNotFoundException("Experience not found with id " + id)
                );
        experienceRepositoryPort.deleteById(id);
    }
}
