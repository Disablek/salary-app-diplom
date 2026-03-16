package com.salaryapp.employeeService.application.port.in.position;

import com.salaryapp.employeeService.domain.exception.position.PositionNotFoundException;
import com.salaryapp.employeeService.domain.model.Position;

import java.util.Optional;
import java.util.UUID;

public interface UpdatePositionUseCase {
    Position execute(UUID id, UpdatePositionCommand updatePositionCommand) throws PositionNotFoundException;

    record UpdatePositionCommand(
            Optional<String> title
    ){}
}
