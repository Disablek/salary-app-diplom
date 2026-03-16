package com.salaryapp.employeeService.application.port.out.persistence;

import com.salaryapp.employeeService.domain.model.Position;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PositionRepositoryPort {
    List<Position> findAll();

    Optional<Position> findById(UUID id);

    void deleteById(UUID id);

    Position save(Position position);
}
