package com.salaryapp.employeeService.application.service.subject;

import com.salaryapp.employeeService.application.port.in.subject.CreateSubjectUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.SubjectRepositoryPort;
import com.salaryapp.employeeService.domain.model.Subject;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CreateSubjectService implements CreateSubjectUseCase {
    private final SubjectRepositoryPort subjectRepositoryPort;

    @Override
    public Subject execute(Subject subject) {
        return subjectRepositoryPort.save(subject);
    }
}
