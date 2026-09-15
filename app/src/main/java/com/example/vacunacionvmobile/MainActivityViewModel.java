package com.example.vacunacionvmobile;

import android.app.Application;
import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.vacunacionvmobile.modelo.Usuario;
import com.example.vacunacionvmobile.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivityViewModel extends AndroidViewModel {
    private MutableLiveData<Usuario> usuario;
    private Context context;

    public MainActivityViewModel(@NonNull Application application) {
        super(application);
        context = application.getApplicationContext();
        usuario = new MutableLiveData<>();
    }

    public LiveData<Usuario> getUsuario() {
        if (usuario == null) {
            usuario = new MutableLiveData<>();
        }
        return usuario;
    }

    public void cargarUsuarioHeader() {
        Usuario cached = ApiClient.obtenerUsuario(context);
        if (cached != null) {
            usuario.setValue(cached);
        }

        String token = ApiClient.usarToken(context);
        if (token != null) {
            ApiClient.ServicioVacunacion servicio = ApiClient.getServicio();
            Call<Usuario> call = servicio.getPerfil(token);
            call.enqueue(new Callback<Usuario>() {
                @Override
                public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        usuario.setValue(response.body());
                        ApiClient.guardarUsuario(context, response.body());
                    }
                }

                @Override
                public void onFailure(Call<Usuario> call, Throwable t) {
                    // Cached user remains visible
                }
            });
        }
    }
}
