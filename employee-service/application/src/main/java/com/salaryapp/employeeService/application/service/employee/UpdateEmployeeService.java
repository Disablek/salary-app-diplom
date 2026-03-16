package com.salaryapp.employeeService.application.service.employee;

import com.salaryapp.employeeService.application.port.in.employee.UpdateEmployeeUseCase;
import com.salaryapp.employeeService.application.port.out.persistence.*;
import com.salaryapp.employeeService.domain.exception.employee.EmployeeNotFoundException;
import com.salaryapp.employeeService.domain.exception.experience.ExperienceNotFoundException;
import com.salaryapp.employeeService.domain.exception.position.PositionNotFoundException;
import com.salaryapp.employeeService.domain.exception.qualification.QualificationNotFoundException;
import com.salaryapp.employeeService.domain.exception.subject.SubjectNotFoundException;
import com.salaryapp.employeeService.domain.model.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class UpdateEmployeeService implements UpdateEmployeeUseCase {
    private final EmployeeRepositoryPort employeeRepositoryPort;
    private final PositionRepositoryPort positionRepositoryPort;
    private final ExperienceRepositoryPort experienceRepositoryPort;
    private final QualificationRepositoryPort qualificationRepositoryPort;
    private final SubjectRepositoryPort subjectRepositoryPort;

    @Override
    public Employee execute(UUID id, UpdateEmployeeCommand command) throws EmployeeNotFoundException {
        Employee employee = employeeRepositoryPort.findById(id)
                .orElseThrow(
                        () -> new EmployeeNotFoundException("Employee not found with id: " + id)
                );
        updatePartially(employee, command);
        return employeeRepositoryPort.save(employee);
    }

    void updatePartially(Employee employee, UpdateEmployeeCommand command){
        if (command.firstName().isPresent())
            employee.setFirstName(command.firstName().get());
        if (command.lastName().isPresent())
            employee.setLastName(command.lastName().get());
        if (command.surName().isPresent())
            employee.setSurName(command.surName().get());
        if (command.positionId().isPresent()) {
            UUID positionId = command.positionId().get();
            Position position = positionRepositoryPort.findById(positionId)
                    .orElseThrow(
                            () -> new PositionNotFoundException("Position with id " + positionId + " not found")
                    );
            employee.setPosition(position);
        }
        if (command.experienceId().isPresent()) {
            UUID experienceId = command.experienceId().get();
            Experience experience = experienceRepositoryPort.findById(experienceId)
                    .orElseThrow(
                            () -> new ExperienceNotFoundException("Experience with id " + experienceId + " not found")
                    );
            employee.setExperience(experience);
        }
        if (command.qualificationId().isPresent()) {
            UUID qualificationId = command.qualificationId().get();
            Qualification qualification = qualificationRepositoryPort.findById(qualificationId)
                    .orElseThrow(
                            () -> new QualificationNotFoundException("Qualification with id " + qualificationId + " not found")
                    );
            employee.setQualification(qualification);
        }
        if (command.subjectId().isPresent()) {
            UUID subjectId = command.subjectId().get();
            Subject subject = subjectRepositoryPort.findById(subjectId)
                    .orElseThrow(
                            () -> new SubjectNotFoundException("Subject with id " + subjectId + " not found")
                    );
            employee.setSubject(subject);
        }
    }
}
