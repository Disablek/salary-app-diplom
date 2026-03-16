package com.salaryapp.employeeService.application.service.qualification;

import com.salaryapp.employeeService.application.port.in.qualification.DeleteQualificationUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.QualificationRepositoryPort;
import com.salaryapp.employeeService.domain.exception.qualification.QualificationNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class DeleteQualificationService implements DeleteQualificationUseCase {
    private final QualificationRepositoryPort qualificationRepositoryPort;

    @Override
    public void execute(UUID id) throws QualificationNotFoundException {
        qualificationRepositoryPort.findById(id)
                .orElseThrow(
                        () -> new QualificationNotFoundException("Qualification not found")
                );
        qualificationRepositoryPort.deleteById(id);
    }
}
