package com.salaryapp.employeeService.application.service.position;

import com.salaryapp.employeeService.application.port.in.position.DeletePositionUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.PositionRepositoryPort;
import com.salaryapp.employeeService.domain.exception.position.PositionNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class DeletePositionService implements DeletePositionUseCase {
    private final PositionRepositoryPort positionRepositoryPort;

    @Override
    public void execute(UUID id) throws PositionNotFoundException {
        positionRepositoryPort.findById(id)
                .orElseThrow(
                        () -> new PositionNotFoundException("Position with id " + id + " not found")
                );
        positionRepositoryPort.deleteById(id);
    }
}
