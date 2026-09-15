package com.example.vacunacionvmobile.modelo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Escuela implements Serializable {
    @SerializedName(value = "escuelaID", alternate = {"EscuelaID", "id", "Id", "ID"})
    private int escuelaID;

    @SerializedName(value = "nombre", alternate = {"Nombre"})
    private String nombre;

    @SerializedName(value = "numero", alternate = {"Numero"})
    private Integer numero;

    @SerializedName(value = "direccion", alternate = {"Direccion"})
    private String direccion;

    public Escuela() {}

    public Escuela(int escuelaID, String nombre, Integer numero, String direccion) {
        this.escuelaID = escuelaID;
        this.nombre = nombre;
        this.numero = numero;
        this.direccion = direccion;
    }

    public int getEscuelaID() {
        return escuelaID;
    }

    public void setEscuelaID(int escuelaID) {
        this.escuelaID = escuelaID;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        if (numero != null && numero > 0) {
            return nombre + " (N° " + numero + ")";
        }
        return nombre;
    }
}
