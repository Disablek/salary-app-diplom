package com.salaryapp.employeeService.application.port.in.position;

import com.salaryapp.employeeService.domain.model.Position;

import java.util.UUID;

public interface GetPositionByIdUseCase {
    Position execute(UUID id);
}
