package com.salaryapp.employeeService.application.service.subject;

import com.salaryapp.employeeService.application.port.in.subject.GetSubjectByIdUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.SubjectRepositoryPort;
import com.salaryapp.employeeService.domain.exception.subject.SubjectNotFoundException;
import com.salaryapp.employeeService.domain.model.Subject;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class GetSubjectByIdService implements GetSubjectByIdUseCase {
    private final SubjectRepositoryPort subjectRepositoryPort;

    @Override
    public Subject execute(UUID id) throws SubjectNotFoundException {
        return subjectRepositoryPort.findById(id).orElseThrow(
                () -> new SubjectNotFoundException("Subject not found with id " + id)
        );
    }
}
