package com.example.vacunacionvmobile.modelo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class RespuestaAlumnos implements Serializable {
    @SerializedName(value = "paginaActual", alternate = {"PaginaActual"})
    private int paginaActual;

    @SerializedName(value = "totalPaginas", alternate = {"TotalPaginas"})
    private int totalPaginas;

    @SerializedName(value = "totalAlumnos", alternate = {"TotalAlumnos"})
    private int totalAlumnos;

    @SerializedName(value = "resultados", alternate = {"Resultados"})
    private List<Alumno> resultados;

    public int getPaginaActual() {
        return paginaActual;
    }

    public void setPaginaActual(int paginaActual) {
        this.paginaActual = paginaActual;
    }

    public int getTotalPaginas() {
        return totalPaginas;
    }

    public void setTotalPaginas(int totalPaginas) {
        this.totalPaginas = totalPaginas;
    }

    public int getTotalAlumnos() {
        return totalAlumnos;
    }

    public void setTotalAlumnos(int totalAlumnos) {
        this.totalAlumnos = totalAlumnos;
    }

    public List<Alumno> getResultados() {
        return resultados;
    }

    public void setResultados(List<Alumno> resultados) {
        this.resultados = resultados;
    }
}
