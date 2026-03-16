package com.salaryapp.employeeService.application.service.subject;

import com.salaryapp.employeeService.application.port.in.subject.GetAllSubjectsUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.SubjectRepositoryPort;
import com.salaryapp.employeeService.domain.model.Subject;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GetAllSubjectsService implements GetAllSubjectsUseCase {
    private final SubjectRepositoryPort subjectRepositoryPort;

    @Override
    public List<Subject> execute() {
        return subjectRepositoryPort.findAll();
    }
}
