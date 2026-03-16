package com.salaryapp.employeeService.application.port.in.employee;

import java.util.UUID;

public interface DeleteEmployeeUseCase {
    void execute(UUID id);
}
