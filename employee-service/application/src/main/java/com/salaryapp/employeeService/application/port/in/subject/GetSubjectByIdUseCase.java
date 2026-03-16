package com.salaryapp.employeeService.application.port.in.subject;

import com.salaryapp.employeeService.domain.model.Subject;

import java.util.UUID;

public interface GetSubjectByIdUseCase {
    Subject execute(UUID id);
}
