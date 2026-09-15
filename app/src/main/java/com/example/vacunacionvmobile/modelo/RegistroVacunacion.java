package com.example.vacunacionvmobile.modelo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class RegistroVacunacion implements Serializable {
    @SerializedName(value = "registroID", alternate = {"RegistroID", "id", "Id", "ID"})
    private int registroID;

    @SerializedName(value = "fechaAplicacion", alternate = {"FechaAplicacion"})
    private String fechaAplicacion;

    @SerializedName(value = "numeroDosis", alternate = {"NumeroDosis"})
    private int numeroDosis;

    @SerializedName(value = "observaciones", alternate = {"Observaciones"})
    private String observaciones;

    @SerializedName(value = "alumnoID", alternate = {"AlumnoID"})
    private int alumnoID;

    @SerializedName(value = "agenteID", alternate = {"AgenteID"})
    private int agenteID;

    @SerializedName(value = "vacunaID", alternate = {"VacunaID"})
    private int vacunaID;

    @SerializedName(value = "lugarVacunacion_EscuelaID", alternate = {"LugarVacunacion_EscuelaID"})
    private int lugarVacunacion_EscuelaID;

    @SerializedName(value = "alumno", alternate = {"Alumno"})
    private Alumno alumno;

    @SerializedName(value = "agente", alternate = {"Agente"})
    private Usuario agente;

    @SerializedName(value = "vacuna", alternate = {"Vacuna"})
    private Vacuna vacuna;

    @SerializedName(value = "escuela", alternate = {"Escuela"})
    private Escuela escuela;

    public RegistroVacunacion() {}

    public RegistroVacunacion(int registroID, String fechaAplicacion, int numeroDosis, String observaciones, int alumnoID, int agenteID, int vacunaID, int lugarVacunacion_EscuelaID) {
        this.registroID = registroID;
        this.fechaAplicacion = fechaAplicacion;
        this.numeroDosis = numeroDosis;
        this.observaciones = observaciones;
        this.alumnoID = alumnoID;
        this.agenteID = agenteID;
        this.vacunaID = vacunaID;
        this.lugarVacunacion_EscuelaID = lugarVacunacion_EscuelaID;
    }

    public int getRegistroID() {
        return registroID;
    }

    public void setRegistroID(int registroID) {
        this.registroID = registroID;
    }

    public String getFechaAplicacion() {
        return fechaAplicacion;
    }

    public void setFechaAplicacion(String fechaAplicacion) {
        this.fechaAplicacion = fechaAplicacion;
    }

    public int getNumeroDosis() {
        return numeroDosis;
    }

    public void setNumeroDosis(int numeroDosis) {
        this.numeroDosis = numeroDosis;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public int getAlumnoID() {
        return alumnoID;
    }

    public void setAlumnoID(int alumnoID) {
        this.alumnoID = alumnoID;
    }

    public int getAgenteID() {
        return agenteID;
    }

    public void setAgenteID(int agenteID) {
        this.agenteID = agenteID;
    }

    public int getVacunaID() {
        return vacunaID;
    }

    public void setVacunaID(int vacunaID) {
        this.vacunaID = vacunaID;
    }

    public int getLugarVacunacion_EscuelaID() {
        return lugarVacunacion_EscuelaID;
    }

    public void setLugarVacunacion_EscuelaID(int lugarVacunacion_EscuelaID) {
        this.lugarVacunacion_EscuelaID = lugarVacunacion_EscuelaID;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public Usuario getAgente() {
        return agente;
    }

    public void setAgente(Usuario agente) {
        this.agente = agente;
    }

    public Vacuna getVacuna() {
        return vacuna;
    }

    public void setVacuna(Vacuna vacuna) {
        this.vacuna = vacuna;
    }

    public Escuela getEscuela() {
        return escuela;
    }

    public void setEscuela(Escuela escuela) {
        this.escuela = escuela;
    }

    public String getNombreDosis() {
        switch (numeroDosis) {
            case 1: return "1ra Dosis";
            case 2: return "2da Dosis";
            case 3: return "Refuerzo";
            default: return "Dosis " + numeroDosis;
        }
    }
}
