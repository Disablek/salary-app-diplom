package com.salaryapp.employeeService.application.port.in.subject;

import java.util.UUID;

public interface DeleteSubjectUseCase {
    void execute(UUID id);
}
