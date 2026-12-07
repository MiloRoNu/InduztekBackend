package com.example.Induztek.dto;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class HistorialCambioDTO {
    @NotBlank
    private String id;

    @NotBlank
    private String recordId;

    @NotNull
    private LocalDateTime editedAt;

    @NotBlank
    private String editedByUsername;

    @NotBlank
    private String editedByName;

    @NotNull
    private List<String> changedFields;

    private List<String> changes;

    public HistorialCambioDTO() {}

    public HistorialCambioDTO(String id, String recordId, LocalDateTime editedAt, String editedByUsername, String editedByName, List<String> changedFields, List<String> changes) {
        this.id = id;
        this.recordId = recordId;
        this.editedAt = editedAt;
        this.editedByUsername = editedByUsername;
        this.editedByName = editedByName;
        this.changedFields = changedFields;
        this.changes = changes;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }
    public LocalDateTime getEditedAt() { return editedAt; }
    public void setEditedAt(LocalDateTime editedAt) { this.editedAt = editedAt; }
    public String getEditedByUsername() { return editedByUsername; }
    public void setEditedByUsername(String editedByUsername) { this.editedByUsername = editedByUsername; }
    public String getEditedByName() { return editedByName; }
    public void setEditedByName(String editedByName) { this.editedByName = editedByName; }
    public List<String> getChangedFields() { return changedFields; }
    public void setChangedFields(List<String> changedFields) { this.changedFields = changedFields; }
    public List<String> getChanges() { return changes; }
    public void setChanges(List<String> changes) { this.changes = changes; }
}
