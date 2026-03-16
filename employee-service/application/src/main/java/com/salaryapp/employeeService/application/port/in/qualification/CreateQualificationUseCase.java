package com.salaryapp.employeeService.application.port.in.qualification;

import com.salaryapp.employeeService.domain.model.Qualification;

public interface CreateQualificationUseCase {
    Qualification execute(Qualification qualification);
}
