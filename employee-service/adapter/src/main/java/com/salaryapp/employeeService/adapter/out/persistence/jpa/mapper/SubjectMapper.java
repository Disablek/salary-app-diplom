package com.salaryapp.employeeService.adapter.out.persistence.jpa.mapper;

import com.salaryapp.employeeService.adapter.out.persistence.jpa.model.SubjectJpaEntity;
import com.salaryapp.employeeService.domain.model.Subject;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface SubjectMapper {

    @Named("toJpaEntity")
    SubjectJpaEntity toJpaEntity(Subject entity);

    @Named("toDomainEntity")
    Subject toDomain(SubjectJpaEntity entity);
}
