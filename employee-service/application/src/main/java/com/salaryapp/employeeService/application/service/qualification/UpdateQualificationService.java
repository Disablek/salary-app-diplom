package com.salaryapp.employeeService.application.service.qualification;

import com.salaryapp.employeeService.application.port.in.qualification.UpdateQualificationUseCase;
import com.salaryapp.employeeService.domain.exception.qualification.QualificationNotFoundException;
import com.salaryapp.employeeService.domain.model.Qualification;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class UpdateQualificationService implements UpdateQualificationUseCase {
    private final UpdateQualificationUseCase updateQualificationUseCase;

    @Override
    public Qualification execute(UUID id, UpdateQualificationCommand updateQualificationCommand)
            throws QualificationNotFoundException {
        return null;
    }

    void updatePartially(Qualification qualification, UpdateQualificationCommand updateQualificationCommand){
        if (updateQualificationCommand.title().isPresent())
            qualification.setTitle(updateQualificationCommand.title().get());
    }
}
