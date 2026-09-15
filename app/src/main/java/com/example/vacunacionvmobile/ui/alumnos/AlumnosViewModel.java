package com.example.vacunacionvmobile.ui.alumnos;

import android.app.Application;
import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.vacunacionvmobile.modelo.Alumno;
import com.example.vacunacionvmobile.modelo.Escuela;
import com.example.vacunacionvmobile.modelo.RespuestaAlumnos;
import com.example.vacunacionvmobile.request.ApiClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AlumnosViewModel extends AndroidViewModel {
    private MutableLiveData<List<Alumno>> listaAlumnos;
    private MutableLiveData<Integer> paginaActual;
    private MutableLiveData<Integer> totalPaginas;
    private MutableLiveData<Boolean> cargando;
    private Context context;

    private Integer escuelaIdFiltro = null;
    private String queryFiltro = null;
    private String turnoFiltro = null;
    private String gradoFiltro = null;

    public AlumnosViewModel(@NonNull Application application) {
        super(application);
        context = application.getApplicationContext();
        listaAlumnos = new MutableLiveData<>();
        cargando = new MutableLiveData<>(false);
        paginaActual = new MutableLiveData<>(1);
        totalPaginas = new MutableLiveData<>(1);
    }

    public LiveData<List<Alumno>> getListaAlumnos() {
        if (listaAlumnos == null) {
            listaAlumnos = new MutableLiveData<>();
        }
        return listaAlumnos;
    }

    public LiveData<Integer> getPaginaActual() {
        return paginaActual;
    }

    public LiveData<Integer> getTotalPaginas() {
        return totalPaginas;
    }

    public LiveData<Boolean> getCargando() {
        return cargando;
    }

    public void setEscuelaFiltro(Escuela escuela) {
        if (escuela != null) {
            escuelaIdFiltro = escuela.getEscuelaID();
        } else {
            escuelaIdFiltro = null;
        }
        paginaActual.setValue(1);
    }

    public void setTurnoFiltro(String turno) {
        if (turno != null && !turno.equalsIgnoreCase("Todos")) {
            this.turnoFiltro = turno;
        } else {
            this.turnoFiltro = null;
        }
        obtenerAlumnos(1);
    }

    public void setGradoFiltro(String grado) {
        if (grado != null && !grado.equalsIgnoreCase("Todos")) {
            this.gradoFiltro = grado;
        } else {
            this.gradoFiltro = null;
        }
        obtenerAlumnos(1);
    }

    public void obtenerAlumnos(int pagina) {
        cargando.setValue(true);
        paginaActual.setValue(pagina);
        String token = ApiClient.usarToken(context);

        ApiClient.ServicioVacunacion servicio = ApiClient.getServicio();
        Call<RespuestaAlumnos> call = servicio.getAlumnos(token, pagina, queryFiltro, escuelaIdFiltro, turnoFiltro, gradoFiltro);
        call.enqueue(new Callback<RespuestaAlumnos>() {
            @Override
            public void onResponse(Call<RespuestaAlumnos> call, Response<RespuestaAlumnos> response) {
                cargando.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    RespuestaAlumnos resp = response.body();
                    listaAlumnos.setValue(resp.getResultados());
                    totalPaginas.setValue(resp.getTotalPaginas() > 0 ? resp.getTotalPaginas() : 1);
                } else {
                    cargarAlumnosMock();
                }
            }

            @Override
            public void onFailure(Call<RespuestaAlumnos> call, Throwable t) {
                cargando.setValue(false);
                Log.d("AlumnosVM", "Error al obtener alumnos: " + t.getMessage());
                cargarAlumnosMock();
            }
        });
    }

    public void buscarAlumnos(String q) {
        this.queryFiltro = (q != null && !q.trim().isEmpty()) ? q.trim() : null;
        obtenerAlumnos(1);
    }

    public void paginaSiguiente() {
        int actual = paginaActual.getValue() != null ? paginaActual.getValue() : 1;
        int max = totalPaginas.getValue() != null ? totalPaginas.getValue() : 1;
        if (actual < max) {
            obtenerAlumnos(actual + 1);
        }
    }

    public void paginaAnterior() {
        int actual = paginaActual.getValue() != null ? paginaActual.getValue() : 1;
        if (actual > 1) {
            obtenerAlumnos(actual - 1);
        }
    }

    private void cargarAlumnosMock() {
        List<Alumno> mock = new ArrayList<>();
        mock.add(new Alumno(1, "Juan", "Pérez", "45.123.456", "2015-04-12", "2664000111", "5to Grado", "Mañana", 1, null));
        mock.add(new Alumno(2, "Sofía", "García", "46.789.012", "2016-08-25", "2664000222", "4to Grado", "Tarde", 1, null));
        mock.add(new Alumno(3, "Lucas", "Martínez", "44.556.778", "2014-02-10", "2664000333", "6to Grado", "Mañana", 2, null));
        mock.add(new Alumno(4, "Elena", "Rodríguez", "47.112.233", "2017-11-05", "2664000444", "3er Grado", "Tarde", 2, null));
        mock.add(new Alumno(5, "Mateo", "López", "45.990.112", "2015-09-18", "2664000555", "5to Grado", "Mañana", 3, null));

        List<Alumno> filtrada = new ArrayList<>();
        for (Alumno a : mock) {
            boolean coincideQuery = (queryFiltro == null) ||
                    a.getNombreCompleto().toLowerCase().contains(queryFiltro.toLowerCase()) ||
                    (a.getDni() != null && a.getDni().contains(queryFiltro));

            boolean coincideTurno = (turnoFiltro == null) ||
                    (a.getTurno() != null && a.getTurno().equalsIgnoreCase(turnoFiltro));

            boolean coincideGrado = (gradoFiltro == null) ||
                    (a.getGrado() != null && a.getGrado().toLowerCase().contains(gradoFiltro.toLowerCase()));

            if (coincideQuery && coincideTurno && coincideGrado) {
                filtrada.add(a);
            }
        }
        listaAlumnos.setValue(filtrada);
        totalPaginas.setValue(1);
    }
}
