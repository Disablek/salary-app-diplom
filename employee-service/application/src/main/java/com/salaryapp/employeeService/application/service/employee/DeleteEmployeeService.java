package com.salaryapp.employeeService.application.service.employee;

import com.salaryapp.employeeService.application.port.in.employee.DeleteEmployeeUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.EmployeeRepositoryPort;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class DeleteEmployeeService implements DeleteEmployeeUseCase {
    private final EmployeeRepositoryPort employeeRepositoryPort;

    @Override
    public void execute(UUID id) {
        employeeRepositoryPort.delete(id);
    }
}
