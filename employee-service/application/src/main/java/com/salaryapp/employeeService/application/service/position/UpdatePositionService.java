package com.salaryapp.employeeService.application.service.position;

import com.salaryapp.employeeService.application.port.in.position.UpdatePositionUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.PositionRepositoryPort;
import com.salaryapp.employeeService.domain.exception.position.PositionNotFoundException;
import com.salaryapp.employeeService.domain.model.Position;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class UpdatePositionService implements UpdatePositionUseCase {
    private final PositionRepositoryPort positionRepositoryPort;

    @Override
    public Position execute(UUID id, UpdatePositionCommand updatePositionCommand) throws PositionNotFoundException {
        Position position = positionRepositoryPort.findById(id)
                .orElseThrow(
                        () -> new PositionNotFoundException("Position with id " + id + " not found")
                );
        updatePartially(position, updatePositionCommand);
        return positionRepositoryPort.save(position);
    }

    void updatePartially(Position position, UpdatePositionCommand updatePositionCommand){
        if (updatePositionCommand.title().isPresent())
            position.setTitle(updatePositionCommand.title().get());
    }
}
