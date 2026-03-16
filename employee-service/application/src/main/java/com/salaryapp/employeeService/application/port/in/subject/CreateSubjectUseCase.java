package com.salaryapp.employeeService.application.port.in.subject;

import com.salaryapp.employeeService.domain.model.Subject;

public interface CreateSubjectUseCase {
    Subject execute(Subject subject);
}
