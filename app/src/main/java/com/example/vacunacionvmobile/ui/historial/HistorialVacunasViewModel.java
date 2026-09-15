package com.example.vacunacionvmobile.ui.historial;

import android.app.Application;
import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.vacunacionvmobile.modelo.Alumno;
import com.example.vacunacionvmobile.modelo.RegistroVacunacion;
import com.example.vacunacionvmobile.modelo.Vacuna;
import com.example.vacunacionvmobile.request.ApiClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HistorialVacunasViewModel extends AndroidViewModel {
    private MutableLiveData<List<RegistroVacunacion>> listaRegistros;
    private MutableLiveData<Boolean> cargando;
    private Context context;

    public HistorialVacunasViewModel(@NonNull Application application) {
        super(application);
        context = application.getApplicationContext();
        listaRegistros = new MutableLiveData<>();
        cargando = new MutableLiveData<>(false);
    }

    public LiveData<List<RegistroVacunacion>> getListaRegistros() {
        if (listaRegistros == null) {
            listaRegistros = new MutableLiveData<>();
        }
        return listaRegistros;
    }

    public LiveData<Boolean> getCargando() {
        return cargando;
    }

    public void obtenerHistorialAlumno(Alumno alumno) {
        cargando.setValue(true);
        String token = ApiClient.usarToken(context);

        int alumnoId = (alumno != null && alumno.getAlumnoID() > 0) ? alumno.getAlumnoID() : 1;

        ApiClient.ServicioVacunacion servicio = ApiClient.getServicio();
        Call<List<RegistroVacunacion>> call = servicio.getRegistrosPorAlumno(token, alumnoId);
        call.enqueue(new Callback<List<RegistroVacunacion>>() {
            @Override
            public void onResponse(Call<List<RegistroVacunacion>> call, Response<List<RegistroVacunacion>> response) {
                cargando.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    listaRegistros.setValue(response.body());
                } else {
                    cargarHistorialMock(alumnoId);
                }
            }

            @Override
            public void onFailure(Call<List<RegistroVacunacion>> call, Throwable t) {
                cargando.setValue(false);
                Log.d("HistorialVM", "Error al obtener historial: " + t.getMessage());
                cargarHistorialMock(alumnoId);
            }
        });
    }

    private void cargarHistorialMock(int alumnoId) {
        List<RegistroVacunacion> mock = new ArrayList<>();
        
        RegistroVacunacion r1 = new RegistroVacunacion(101, "2026-06-08", 1, "No presentó reacciones adversas inmediatas.", alumnoId, 1, 1, 1);
        r1.setVacuna(new Vacuna(1, "Sabin (Polio)", "Prevención de Poliomielitis", "882"));
        mock.add(r1);

        RegistroVacunacion r2 = new RegistroVacunacion(102, "2025-11-20", 2, "Tolerancia excelente.", alumnoId, 1, 2, 1);
        r2.setVacuna(new Vacuna(2, "Triple Viral (SRP)", "Sarampión, Rubéola y Parotiditis", "415"));
        mock.add(r2);

        RegistroVacunacion r3 = new RegistroVacunacion(103, "2025-05-15", 3, "Refuerzo anual completado.", alumnoId, 1, 3, 1);
        r3.setVacuna(new Vacuna(3, "Triple Bacteriana Celular (DTP)", "Difteria, Tétanos y Tos Convulsa", "109"));
        mock.add(r3);

        listaRegistros.setValue(mock);
    }
}
