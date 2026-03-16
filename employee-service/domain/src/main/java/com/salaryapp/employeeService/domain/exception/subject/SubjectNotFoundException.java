package com.salaryapp.employeeService.domain.exception.subject;

public class SubjectNotFoundException extends RuntimeException {
    public SubjectNotFoundException(String message) {
        super(message);
    }
}
