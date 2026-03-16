package com.salaryapp.employeeService.application.port.in.subject;

import com.salaryapp.employeeService.domain.exception.subject.SubjectNotFoundException;
import com.salaryapp.employeeService.domain.model.Subject;

import java.util.Optional;
import java.util.UUID;

public interface UpdateSubjectUseCase {
    Subject execute(UUID id, UpdateSubjectCommand command) throws SubjectNotFoundException;

    record UpdateSubjectCommand(
            Optional<String> title
    ){}
}
