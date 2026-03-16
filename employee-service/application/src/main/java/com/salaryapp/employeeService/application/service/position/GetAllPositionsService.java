package com.salaryapp.employeeService.application.service.position;

import com.salaryapp.employeeService.application.port.in.position.GetAllPositionsUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.PositionRepositoryPort;
import com.salaryapp.employeeService.domain.model.Position;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GetAllPositionsService implements GetAllPositionsUseCase {
    private final PositionRepositoryPort positionRepositoryPort;

    @Override
    public List<Position> execute() {
        return positionRepositoryPort.findAll();
    }
}
