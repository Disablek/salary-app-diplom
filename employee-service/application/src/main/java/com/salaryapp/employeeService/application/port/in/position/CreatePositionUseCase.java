package com.salaryapp.employeeService.application.port.in.position;

import com.salaryapp.employeeService.domain.model.Position;

public interface CreatePositionUseCase {
    Position execute(Position position);
}
