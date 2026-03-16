package com.salaryapp.employeeService.adapter.out.persistence.jpa.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@Table(name = "experience")
@NoArgsConstructor
public class EmployeeJpaEntity extends BaseAuditingJpaEntity {
    @NotEmpty
    @Column(name = "first_name")
    private String firstName;

    @NotEmpty
    @Column(name = "last_name")
    private String lastName;

    @Column(name = "sur_name")
    private String surName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "position_id")
    private PositionJpaEntity position;

    @ManyToOne
    @JoinColumn(name = "experience_id")
    private ExperienceJpaEntity experience;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private SubjectJpaEntity subject;

    @ManyToOne
    @JoinColumn(name = "qualification_id")
    private QualificationJpaEntity qualification;
}
