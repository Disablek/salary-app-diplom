package com.salaryapp.employeeService.domain.model;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

public abstract class BaseAuditingEntity implements Serializable {
    @Serial
    private static final long serialVersionUID = 4681401402666658611L;

    private UUID id;

    private UUID updatedById;

    private LocalDateTime updatedAt;

    private final UUID createdById;

    private final LocalDateTime createdAt;

    public BaseAuditingEntity(UUID id, UUID updatedById, LocalDateTime updatedAt, UUID createdById, LocalDateTime createdAt) {
        this.id = id;
        this.updatedById = updatedById;
        this.updatedAt = updatedAt;
        this.createdById = createdById;
        this.createdAt = createdAt;
    }

    public UUID getCreatedById() {
        return createdById;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getUpdatedById() {
        return updatedById;
    }

    public void setUpdatedById(UUID updatedById) {
        this.updatedById = updatedById;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
