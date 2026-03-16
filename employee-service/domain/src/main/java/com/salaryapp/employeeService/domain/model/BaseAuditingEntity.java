package com.salaryapp.employeeService.domain.model;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

public abstract class BaseAuditingEntity implements Serializable {
    @Serial
    private static final long serialVersionUID = 4681401402666658611L;

    private UUID id;

    private UUID updatedBy;

    private LocalDateTime updatedAt;

    private final UUID createdBy;

    private final LocalDateTime createdAt;

    public BaseAuditingEntity(UUID id, UUID updatedBy, LocalDateTime updatedAt, UUID createdBy, LocalDateTime createdAt) {
        this.id = id;
        this.updatedBy = updatedBy;
        this.updatedAt = updatedAt;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
    }

    public UUID getCreatedBy() {
        return createdBy;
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

    public UUID getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(UUID updatedBy) {
        this.updatedBy = updatedBy;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
