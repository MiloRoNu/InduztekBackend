package com.example.Induztek.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class RegistroTerrenoUpdateDTO {
    @NotBlank
    private String editorUsername; // Quien realiza la edición para el historial

    @NotBlank
    private String editorName;

    private String codEquipo;

    private String photoUrlOrBase64;

    @NotNull
    @Size(max = 7, message = "No se pueden tener más de 7 items de mantenimiento")
    private List<@Valid DetalleMantenimientoDTO> maintenanceItems;

    @NotNull
    @Valid
    private PruebaElectricaDTO electricalTest;

    private List<String> changes; // Lista de campos que han cambiado

    public RegistroTerrenoUpdateDTO() {}

    public RegistroTerrenoUpdateDTO(String editorUsername, String editorName, String photoUrlOrBase64, String codEquipo,
                                    List<DetalleMantenimientoDTO> maintenanceItems,
                                    PruebaElectricaDTO electricalTest, List<String> changes) {
        this.editorUsername = editorUsername;
        this.editorName = editorName;
        this.photoUrlOrBase64 = photoUrlOrBase64;
        this.codEquipo = codEquipo;
        this.maintenanceItems = maintenanceItems;
        this.electricalTest = electricalTest;
        this.changes = changes;
    }

    public String getEditorUsername() { return editorUsername; }
    public void setEditorUsername(String editorUsername) { this.editorUsername = editorUsername; }
    public String getEditorName() { return editorName; }
    public void setEditorName(String editorName) { this.editorName = editorName; }
    public String getPhotoUrlOrBase64() { return photoUrlOrBase64; }
    public void setPhotoUrlOrBase64(String photoUrlOrBase64) { this.photoUrlOrBase64 = photoUrlOrBase64; }
    public List<DetalleMantenimientoDTO> getMaintenanceItems() { return maintenanceItems; }
    public void setMaintenanceItems(List<DetalleMantenimientoDTO> maintenanceItems) { this.maintenanceItems = maintenanceItems; }
    public PruebaElectricaDTO getElectricalTest() { return electricalTest; }
    public void setElectricalTest(PruebaElectricaDTO electricalTest) { this.electricalTest = electricalTest; }
    public String getCodEquipo() { return codEquipo; }
    public void setCodEquipo(String codEquipo) { this.codEquipo = codEquipo; }
    public List<String> getChanges() { return changes; }
    public void setChanges(List<String> changes) { this.changes = changes; }
}