package com.salaryapp.employeeService.adapter.out.persistence.jpa.mapper;

import com.salaryapp.employeeService.adapter.out.persistence.jpa.model.ExperienceJpaEntity;
import com.salaryapp.employeeService.domain.model.Experience;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ExperienceMapper {
    @Named("toJpaExperience")
    ExperienceJpaEntity toJpaEntity(Experience entity);

    @Named("toDomainExperience")
    Experience toDomain(ExperienceJpaEntity entity);
}
