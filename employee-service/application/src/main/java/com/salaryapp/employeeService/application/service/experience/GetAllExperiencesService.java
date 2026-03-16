package com.salaryapp.employeeService.application.service.experience;

import com.salaryapp.employeeService.application.port.in.experience.GetAllExperiencesUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.ExperienceRepositoryPort;
import com.salaryapp.employeeService.domain.model.Experience;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GetAllExperiencesService implements GetAllExperiencesUseCase {
    private final ExperienceRepositoryPort experienceRepositoryPort;

    @Override
    public List<Experience> execute() {
        return experienceRepositoryPort.findAll();
    }
}
