package com.salaryapp.employeeService.application.service.employee;

import com.salaryapp.employeeService.application.port.in.employee.GetEmployeeByIdUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.EmployeeRepositoryPort;
import com.salaryapp.employeeService.domain.exception.employee.EmployeeNotFoundException;
import com.salaryapp.employeeService.domain.model.Employee;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class GetEmployeeByIdService implements GetEmployeeByIdUseCase {
    private final EmployeeRepositoryPort employeeRepositoryPort;

    @Override
    public Employee execute(UUID id) throws EmployeeNotFoundException {
        return employeeRepositoryPort.findById(id)
                .orElseThrow(
                        () -> new EmployeeNotFoundException("Employee not found with id " + id)
                );
    }
}
