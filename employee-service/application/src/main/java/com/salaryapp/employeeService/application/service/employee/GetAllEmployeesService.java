package com.salaryapp.employeeService.application.service.employee;

import com.salaryapp.employeeService.application.port.in.employee.GetAllEmployeesUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.EmployeeRepositoryPort;
import com.salaryapp.employeeService.domain.model.Employee;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GetAllEmployeesService implements GetAllEmployeesUseCase {
    private final EmployeeRepositoryPort employeeRepositoryPort;

    @Override
    public List<Employee> execute() {
        return employeeRepositoryPort.findAll();
    }
}
