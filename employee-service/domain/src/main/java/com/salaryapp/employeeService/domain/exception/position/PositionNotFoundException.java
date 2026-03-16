package com.salaryapp.employeeService.domain.exception.position;

public class PositionNotFoundException extends RuntimeException {
    public PositionNotFoundException(String message) {
        super(message);
    }
}
