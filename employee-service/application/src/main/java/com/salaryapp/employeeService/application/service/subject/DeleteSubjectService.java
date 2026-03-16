package com.salaryapp.employeeService.application.service.subject;

import com.salaryapp.employeeService.application.port.in.subject.DeleteSubjectUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.SubjectRepositoryPort;
import com.salaryapp.employeeService.domain.exception.subject.SubjectNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class DeleteSubjectService implements DeleteSubjectUseCase {
    private final SubjectRepositoryPort subjectRepositoryPort;

    @Override
    public void execute(UUID id) throws SubjectNotFoundException {
        subjectRepositoryPort.findById(id)
                        .orElseThrow(
                                () -> new SubjectNotFoundException("Subject not found with id " + id)
                        );
        subjectRepositoryPort.deleteById(id);
    }
}
