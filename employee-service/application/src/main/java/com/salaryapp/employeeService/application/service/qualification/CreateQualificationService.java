package com.salaryapp.employeeService.application.service.qualification;

import com.salaryapp.employeeService.application.port.in.qualification.CreateQualificationUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.QualificationRepositoryPort;
import com.salaryapp.employeeService.domain.model.Qualification;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CreateQualificationService implements CreateQualificationUseCase {
    private final QualificationRepositoryPort qualificationRepositoryPort;

    @Override
    public Qualification execute(Qualification qualification) {
        return qualificationRepositoryPort.save(qualification);
    }
}
