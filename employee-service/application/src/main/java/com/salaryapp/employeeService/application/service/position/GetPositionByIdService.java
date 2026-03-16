package com.salaryapp.employeeService.application.service.position;

import com.salaryapp.employeeService.application.port.in.position.GetPositionByIdUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.PositionRepositoryPort;
import com.salaryapp.employeeService.domain.exception.position.PositionNotFoundException;
import com.salaryapp.employeeService.domain.model.Position;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class GetPositionByIdService implements GetPositionByIdUseCase {
    private final PositionRepositoryPort positionRepositoryPort;

    @Override
    public Position execute(UUID id) throws PositionNotFoundException {
        return positionRepositoryPort.findById(id)
                .orElseThrow(
                        () -> new PositionNotFoundException("Position with id " + id + " not found")
                );
    }
}
