package com.salaryapp.employeeService.application.service.employee;

import com.salaryapp.employeeService.application.port.in.employee.CreateEmployeeUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.EmployeeRepositoryPort;
import com.salaryapp.employeeService.domain.model.Employee;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CreateEmployeeService implements CreateEmployeeUseCase {

    private final EmployeeRepositoryPort employeeRepositoryPort;

    @Override
    public Employee execute(Employee employee) {
        return employeeRepositoryPort.save(employee);
    }
}
