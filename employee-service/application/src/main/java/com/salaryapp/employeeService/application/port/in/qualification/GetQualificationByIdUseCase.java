package com.salaryapp.employeeService.application.port.in.qualification;

import com.salaryapp.employeeService.domain.model.Qualification;

import java.util.UUID;

public interface GetQualificationByIdUseCase {
    Qualification execute(UUID id);
}
