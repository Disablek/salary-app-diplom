package com.salaryapp.employeeService.application.port.in.employee;

import com.salaryapp.employeeService.domain.model.Employee;

import java.util.Optional;
import java.util.UUID;

public interface UpdateEmployeeUseCase {
    Employee execute(UUID id, UpdateEmployeeCommand employee);

    record UpdateEmployeeCommand(
            Optional<String> firstName,
            Optional<String> lastName,
            Optional<String> surName,
            Optional<UUID> positionId,
            Optional<UUID> subjectId,
            Optional<UUID> experienceId,
            Optional<UUID> qualificationId
    ){}
}
