package com.example.vacunacionvmobile.modelo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Vacuna implements Serializable {
    @SerializedName(value = "vacunaID", alternate = {"VacunaID", "id", "Id", "ID"})
    private int vacunaID;

    @SerializedName(value = "nombreVacuna", alternate = {"NombreVacuna", "nombre", "Nombre"})
    private String nombreVacuna;

    @SerializedName(value = "descripcion", alternate = {"Descripcion"})
    private String descripcion;

    @SerializedName(value = "lote", alternate = {"Lote"})
    private String lote;

    public Vacuna() {}

    public Vacuna(int vacunaID, String nombreVacuna, String descripcion, String lote) {
        this.vacunaID = vacunaID;
        this.nombreVacuna = nombreVacuna;
        this.descripcion = descripcion;
        this.lote = lote;
    }

    public int getVacunaID() {
        return vacunaID;
    }

    public void setVacunaID(int vacunaID) {
        this.vacunaID = vacunaID;
    }

    public String getNombreVacuna() {
        return nombreVacuna;
    }

    public void setNombreVacuna(String nombreVacuna) {
        this.nombreVacuna = nombreVacuna;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    @Override
    public String toString() {
        if (lote != null && !lote.isEmpty()) {
            return nombreVacuna + " - Lote " + lote;
        }
        return nombreVacuna;
    }
}
