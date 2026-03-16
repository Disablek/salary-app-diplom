package com.salaryapp.employeeService.adapter.out.persistence.jpa.mapper;

import com.salaryapp.employeeService.adapter.out.persistence.jpa.model.QualificationJpaEntity;
import com.salaryapp.employeeService.domain.model.Qualification;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface QualificationMapper {

    @Named("toJpaQualification")
    QualificationJpaEntity toJpaEntity(Qualification entity);

    @Named("toDomainQualification")
    Qualification toDomain(QualificationJpaEntity entity);
}
