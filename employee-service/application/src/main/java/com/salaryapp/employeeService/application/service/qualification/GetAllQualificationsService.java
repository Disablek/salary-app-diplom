package com.salaryapp.employeeService.application.service.qualification;

import com.salaryapp.employeeService.application.port.in.qualification.GetAllQualificationsUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.QualificationRepositoryPort;
import com.salaryapp.employeeService.domain.model.Qualification;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GetAllQualificationsService implements GetAllQualificationsUseCase {
    private final QualificationRepositoryPort qualificationRepositoryPort;

    @Override
    public List<Qualification> execute() {
        return qualificationRepositoryPort.findAll();
    }
}
