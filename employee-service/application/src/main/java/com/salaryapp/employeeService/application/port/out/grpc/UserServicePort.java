package com.salaryapp.employeeService.application.port.out.grpc;

import com.salaryapp.employeeService.application.dto.UserDetailsDto;

import java.util.UUID;

public interface UserServicePort {
    UserDetailsDto getUserDetails(UUID id);
}
