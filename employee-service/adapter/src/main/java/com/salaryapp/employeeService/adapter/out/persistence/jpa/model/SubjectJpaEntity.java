package com.salaryapp.employeeService.adapter.out.persistence.jpa.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "subject")
@AllArgsConstructor
@NoArgsConstructor
public class SubjectJpaEntity extends BaseAuditingJpaEntity {

    @NotEmpty
    @Column(nullable = false, unique = true)
    private String title;
}
