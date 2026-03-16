package com.salaryapp.employeeService.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Employee extends BaseAuditingEntity {
    private String firstName;

    private String lastName;

    private String surName;

    private Position position;

    private Subject subject;

    private Qualification qualification;

    private Experience experience;

    public Employee(UUID id, UUID updatedById, LocalDateTime updatedAt, UUID createdById, LocalDateTime createdAt,
                    String firstName, String lastName, String surName, Position position, Subject subject,
                    Qualification qualification, Experience experience) {
        super(id, updatedById, updatedAt, createdById, createdAt);
        this.firstName = firstName;
        this.lastName = lastName;
        this.surName = surName;
        this.position = position;
        this.subject = subject;
        this.qualification = qualification;
        this.experience = experience;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getSurName() {
        return surName;
    }

    public void setSurName(String surName) {
        this.surName = surName;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public Qualification getQualification() {
        return qualification;
    }

    public void setQualification(Qualification qualification) {
        this.qualification = qualification;
    }

    public Experience getExperience() {
        return experience;
    }

    public void setExperience(Experience experience) {
        this.experience = experience;
    }

}
