package com.salaryapp.employeeService.application.port.in.qualification;

import com.salaryapp.employeeService.domain.model.Qualification;

import java.util.Optional;
import java.util.UUID;

public interface UpdateQualificationUseCase {
    Qualification execute(UUID id, UpdateQualificationCommand updateQualificationCommand);

    record UpdateQualificationCommand(
            Optional<String> title
    ){}
}
