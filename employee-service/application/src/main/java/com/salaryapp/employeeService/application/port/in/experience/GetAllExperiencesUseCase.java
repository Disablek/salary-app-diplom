package com.salaryapp.employeeService.application.port.in.experience;

import com.salaryapp.employeeService.domain.model.Experience;

import java.util.List;

public interface GetAllExperiencesUseCase {
    List<Experience> execute();
}
