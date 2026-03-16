package com.salaryapp.employeeService.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Qualification extends BaseAuditingEntity {
    private String title;

    public Qualification(UUID id, UUID updatedById, LocalDateTime updatedAt, UUID createdById, LocalDateTime createdAt,
                    String title) {
        super(id, updatedById, updatedAt, createdById, createdAt);
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
