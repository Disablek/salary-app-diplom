package com.salaryapp.employeeService.application.port.in.subject;

import com.salaryapp.employeeService.domain.model.Subject;

import java.util.List;

public interface GetAllSubjectsUseCase {
    List<Subject> execute();
}
