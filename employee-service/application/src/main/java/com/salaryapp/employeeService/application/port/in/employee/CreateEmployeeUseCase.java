package com.salaryapp.employeeService.application.port.in.employee;

import com.salaryapp.employeeService.domain.model.Employee;

public interface CreateEmployeeUseCase {
    Employee execute(Employee employee);
}
