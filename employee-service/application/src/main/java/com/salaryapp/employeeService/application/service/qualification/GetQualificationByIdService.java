package com.salaryapp.employeeService.application.service.qualification;

import com.salaryapp.employeeService.application.port.in.qualification.GetQualificationByIdUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.QualificationRepositoryPort;
import com.salaryapp.employeeService.domain.exception.qualification.QualificationNotFoundException;
import com.salaryapp.employeeService.domain.model.Qualification;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class GetQualificationByIdService implements GetQualificationByIdUseCase {
    private final QualificationRepositoryPort qualificationRepositoryPort;

    @Override
    public Qualification execute(UUID id) throws QualificationNotFoundException {
        return qualificationRepositoryPort.findById(id)
                .orElseThrow(
                        () -> new QualificationNotFoundException("Qualification not found")
                );
    }
}
