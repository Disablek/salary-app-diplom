package com.salaryapp.employeeService.domain.exception.qualification;

public class QualificationNotFoundException extends RuntimeException {
    public QualificationNotFoundException(String message) {
        super(message);
    }
}
