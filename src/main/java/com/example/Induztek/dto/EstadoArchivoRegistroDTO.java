package com.example.Induztek.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EstadoArchivoRegistroDTO {
    @NotBlank
    private String recordId;

    private boolean archived;

    @NotBlank
    private String action; // "ARCHIVED" o "RESTORED"

    @NotNull
    private LocalDateTime updatedAt;

    private String adminName;

    public EstadoArchivoRegistroDTO() {}

    public EstadoArchivoRegistroDTO(String recordId, boolean archived, String action, LocalDateTime updatedAt, String adminName) {
        this.recordId = recordId;
        this.archived = archived;
        this.action = action;
        this.updatedAt = updatedAt;
        this.adminName = adminName;
    }

    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }
    public boolean isArchived() { return archived; }
    public void setArchived(boolean archived) { this.archived = archived; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public String getAdminName() { return adminName; }
    public void setAdminName(String adminName) { this.adminName = adminName; }
}