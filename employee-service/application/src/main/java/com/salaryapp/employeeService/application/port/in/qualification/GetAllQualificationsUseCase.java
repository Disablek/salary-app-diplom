package com.salaryapp.employeeService.application.port.in.qualification;

import com.salaryapp.employeeService.domain.model.Qualification;

import java.util.List;

public interface GetAllQualificationsUseCase {
    List<Qualification> execute();
}
