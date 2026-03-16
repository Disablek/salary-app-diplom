package com.salaryapp.employeeService.adapter.out.persistence.jpa.mapper;

import com.salaryapp.employeeService.adapter.out.persistence.jpa.model.PositionJpaEntity;
import com.salaryapp.employeeService.domain.model.Position;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface PositionMapper {

    @Named("toJpaPosition")
    PositionJpaEntity toJpaEntity(PositionJpaEntity entity);

    @Named("toDomainPosition")
    Position toDomain(PositionJpaEntity entity);
}
