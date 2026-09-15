package com.example.vacunacionvmobile.ui.escuelas;

import android.app.Application;
import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.vacunacionvmobile.modelo.Escuela;
import com.example.vacunacionvmobile.request.ApiClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EscuelasViewModel extends AndroidViewModel {
    private MutableLiveData<List<Escuela>> listaEscuelas;
    private MutableLiveData<Boolean> cargando;
    private MutableLiveData<String> error;
    private Context context;

    public EscuelasViewModel(@NonNull Application application) {
        super(application);
        context = application.getApplicationContext();
        listaEscuelas = new MutableLiveData<>();
        error = new MutableLiveData<>();
        cargando = new MutableLiveData<>(false);
    }

    public LiveData<List<Escuela>> getListaEscuelas() {
        if (listaEscuelas == null) {
            listaEscuelas = new MutableLiveData<>();
        }
        return listaEscuelas;
    }

    public LiveData<Boolean> getCargando() {
        return cargando;
    }

    public LiveData<String> getError() {
        if (error == null) {
            error = new MutableLiveData<>();
        }
        return error;
    }

    public void obtenerEscuelas() {
        cargando.setValue(true);
        String token = ApiClient.usarToken(context);

        ApiClient.ServicioVacunacion servicio = ApiClient.getServicio();
        Call<List<Escuela>> call = servicio.getEscuelas(token);
        call.enqueue(new Callback<List<Escuela>>() {
            @Override
            public void onResponse(Call<List<Escuela>> call, Response<List<Escuela>> response) {
                cargando.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    listaEscuelas.setValue(response.body());
                } else {
                    cargarEscuelasMock();
                }
            }

            @Override
            public void onFailure(Call<List<Escuela>> call, Throwable t) {
                cargando.setValue(false);
                Log.d("EscuelasVM", "Error al obtener escuelas: " + t.getMessage());
                cargarEscuelasMock();
            }
        });
    }

    public void buscarEscuelas(String query) {
        if (query == null || query.trim().isEmpty()) {
            obtenerEscuelas();
            return;
        }

        cargando.setValue(true);
        String token = ApiClient.usarToken(context);
        ApiClient.ServicioVacunacion servicio = ApiClient.getServicio();
        Call<List<Escuela>> call = servicio.buscarEscuelas(token, query);
        call.enqueue(new Callback<List<Escuela>>() {
            @Override
            public void onResponse(Call<List<Escuela>> call, Response<List<Escuela>> response) {
                cargando.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    listaEscuelas.setValue(response.body());
                } else {
                    filtrarLocal(query);
                }
            }

            @Override
            public void onFailure(Call<List<Escuela>> call, Throwable t) {
                cargando.setValue(false);
                filtrarLocal(query);
            }
        });
    }

    private void cargarEscuelasMock() {
        List<Escuela> mock = new ArrayList<>();
        mock.add(new Escuela(1, "Escuela N° 17 'Polo Godoy'", 17, "Av. Fuerza Aérea 2850"));
        mock.add(new Escuela(2, "Colegio San José", 2, "Calle Mitre 450"));
        mock.add(new Escuela(3, "Escuela Técnica N° 4", 4, "Bv. Sarmiento 1200"));
        mock.add(new Escuela(4, "Escuela Primaria Sarmiento", 1, "Av. Illia esq. Falucho"));
        listaEscuelas.setValue(mock);
    }

    private void filtrarLocal(String query) {
        List<Escuela> actual = listaEscuelas.getValue();
        if (actual == null) {
            cargarEscuelasMock();
            actual = listaEscuelas.getValue();
        }
        if (actual != null) {
            List<Escuela> filtradas = new ArrayList<>();
            for (Escuela e : actual) {
                if (e.getNombre().toLowerCase().contains(query.toLowerCase()) ||
                    (e.getDireccion() != null && e.getDireccion().toLowerCase().contains(query.toLowerCase()))) {
                    filtradas.add(e);
                }
            }
            listaEscuelas.setValue(filtradas);
        }
    }
}
