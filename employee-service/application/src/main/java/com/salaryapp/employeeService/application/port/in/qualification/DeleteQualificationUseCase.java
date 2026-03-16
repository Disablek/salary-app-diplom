package com.salaryapp.employeeService.application.port.in.qualification;

import java.util.UUID;

public interface DeleteQualificationUseCase {
    void execute(UUID id);
}
