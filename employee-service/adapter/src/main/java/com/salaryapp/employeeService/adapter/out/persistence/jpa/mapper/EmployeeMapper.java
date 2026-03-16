package com.salaryapp.employeeService.adapter.out.persistence.jpa.mapper;

import com.salaryapp.employeeService.adapter.out.persistence.jpa.model.EmployeeJpaEntity;
import com.salaryapp.employeeService.domain.model.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ExperienceMapper.class, PositionMapper.class, QualificationMapper.class,
SubjectMapper.class})
public interface EmployeeMapper {

    @Mapping(target = "qualification", source = "qualification", qualifiedByName = "toDomainQualification")
    @Mapping(target = "position", source = "position", qualifiedByName = "toDomainPosition")
    @Mapping(target = "experience", source = "experience", qualifiedByName = "toDomainExperience")
    @Mapping(target = "subject", source = "subject", qualifiedByName = "toDomainSubject")
    Employee toDomain(EmployeeJpaEntity entity);

    @Mapping(target = "qualification", source = "qualification", qualifiedByName = "toDomainQualification")
    @Mapping(target = "position", source = "position", qualifiedByName = "toDomainPosition")
    @Mapping(target = "experience", source = "experience", qualifiedByName = "toDomainExperience")
    @Mapping(target = "subject", source = "subject", qualifiedByName = "toDomainSubject")
    EmployeeJpaEntity toJpaEntity(Employee employee);
}
