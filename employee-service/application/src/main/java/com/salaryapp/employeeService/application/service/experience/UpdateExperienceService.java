package com.salaryapp.employeeService.application.service.experience;

import com.salaryapp.employeeService.application.port.in.experience.UpdateExperienceUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.ExperienceRepositoryPort;
import com.salaryapp.employeeService.domain.exception.experience.ExperienceNotFoundException;
import com.salaryapp.employeeService.domain.model.Experience;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class UpdateExperienceService implements UpdateExperienceUseCase {
    private final ExperienceRepositoryPort experienceRepositoryPort;

    @Override
    public Experience execute(UUID id, UpdateExperienceCommand command) {
        Experience experience = experienceRepositoryPort.findById(id)
                .orElseThrow(
                        () -> new ExperienceNotFoundException("Experience not found with id " + id)
                );
        updatePartially(experience, command);
        return experienceRepositoryPort.save(experience);
    }

    public void updatePartially(Experience experience, UpdateExperienceCommand command) {
        if (command.title().isPresent())
            experience.setTitle(command.title().get());
    }
}
