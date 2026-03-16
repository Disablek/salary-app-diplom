package com.salaryapp.employeeService.application.port.in.position;

import java.util.UUID;

public interface DeletePositionUseCase {
    void execute(UUID id);
}
