package com.salaryapp.employeeService.application.port.in.employee;

import com.salaryapp.employeeService.domain.model.Employee;

import java.util.UUID;

public interface GetEmployeeByIdUseCase {
    Employee execute(UUID id);
}
