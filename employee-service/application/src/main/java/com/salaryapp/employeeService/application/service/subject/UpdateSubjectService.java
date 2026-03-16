package com.salaryapp.employeeService.application.service.subject;

import com.salaryapp.employeeService.application.port.in.subject.UpdateSubjectUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.SubjectRepositoryPort;
import com.salaryapp.employeeService.domain.exception.subject.SubjectNotFoundException;
import com.salaryapp.employeeService.domain.model.Subject;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class UpdateSubjectService implements UpdateSubjectUseCase {
    private final SubjectRepositoryPort subjectRepositoryPort;

    @Override
    public Subject execute(UUID id, UpdateSubjectCommand command) throws SubjectNotFoundException {
        Subject subject = subjectRepositoryPort.findById(id).orElseThrow(
                () -> new SubjectNotFoundException("Subject not found with id " + id)
        );
        updatePartially(subject, command);
        return subjectRepositoryPort.save(subject);
    }

    void updatePartially(Subject subject, UpdateSubjectCommand command){
        if (command.title().isPresent())
            subject.setTitle(command.title().get());
    }
}
