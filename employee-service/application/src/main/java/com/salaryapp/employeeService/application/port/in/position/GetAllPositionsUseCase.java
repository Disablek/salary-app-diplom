package com.salaryapp.employeeService.application.port.in.position;

import com.salaryapp.employeeService.domain.model.Position;
import java.util.List;

public interface GetAllPositionsUseCase {
    List<Position> execute();
}
