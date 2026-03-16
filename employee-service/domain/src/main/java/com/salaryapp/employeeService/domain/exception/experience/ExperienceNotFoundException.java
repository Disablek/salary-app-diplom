package com.salaryapp.employeeService.domain.exception.experience;

public class ExperienceNotFoundException extends RuntimeException {
    public ExperienceNotFoundException(String message) {
        super(message);
    }
}
