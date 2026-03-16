package com.salaryapp.employeeService.application.port.in.employee;

import com.salaryapp.employeeService.domain.model.Employee;

import java.util.List;

public interface GetAllEmployeesUseCase {
    List<Employee> execute();
}
