package com.example.vacunacionvmobile.modelo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Alumno implements Serializable {
    @SerializedName(value = "alumnoID", alternate = {"AlumnoID", "id", "Id", "ID"})
    private int alumnoID;

    @SerializedName(value = "nombre", alternate = {"Nombre"})
    private String nombre;

    @SerializedName(value = "apellido", alternate = {"Apellido"})
    private String apellido;

    @SerializedName(value = "dni", alternate = {"DNI", "Dni"})
    private String dni;

    @SerializedName(value = "fechaNacimiento", alternate = {"FechaNacimiento"})
    private String fechaNacimiento;

    @SerializedName(value = "telefonoTutor", alternate = {"TelefonoTutor"})
    private String telefonoTutor;

    @SerializedName(value = "grado", alternate = {"Grado"})
    private String grado;

    @SerializedName(value = "turno", alternate = {"Turno"})
    private String turno;

    @SerializedName(value = "escuelaID", alternate = {"EscuelaID"})
    private int escuelaID;

    @SerializedName(value = "escuela", alternate = {"Escuela"})
    private Escuela escuela;

    public Alumno() {}

    public Alumno(int alumnoID, String nombre, String apellido, String dni, String fechaNacimiento, String telefonoTutor, String grado, String turno, int escuelaID, Escuela escuela) {
        this.alumnoID = alumnoID;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.fechaNacimiento = fechaNacimiento;
        this.telefonoTutor = telefonoTutor;
        this.grado = grado;
        this.turno = turno;
        this.escuelaID = escuelaID;
        this.escuela = escuela;
    }

    public int getAlumnoID() {
        return alumnoID;
    }

    public void setAlumnoID(int alumnoID) {
        this.alumnoID = alumnoID;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getTelefonoTutor() {
        return telefonoTutor;
    }

    public void setTelefonoTutor(String telefonoTutor) {
        this.telefonoTutor = telefonoTutor;
    }

    public String getGrado() {
        return grado;
    }

    public void setGrado(String grado) {
        this.grado = grado;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public int getEscuelaID() {
        return escuelaID;
    }

    public void setEscuelaID(int escuelaID) {
        this.escuelaID = escuelaID;
    }

    public Escuela getEscuela() {
        return escuela;
    }

    public void setEscuela(Escuela escuela) {
        this.escuela = escuela;
    }

    public String getNombreCompleto() {
        return (apellido != null ? apellido : "") + ", " + (nombre != null ? nombre : "");
    }

    @Override
    public String toString() {
        return getNombreCompleto() + (dni != null ? " (DNI: " + dni + ")" : "");
    }
}
