package com.salaryapp.employeeService.application.service.position;

import com.salaryapp.employeeService.application.port.in.position.CreatePositionUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.PositionRepositoryPort;
import com.salaryapp.employeeService.domain.model.Position;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CreatePositionService implements CreatePositionUseCase {
    private final PositionRepositoryPort positionRepositoryPort;

    @Override
    public Position execute(Position position) {
        return positionRepositoryPort.save(position);
    }
}
