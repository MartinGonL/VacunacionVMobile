package com.example.vacunacionvmobile.ui.perfil;

import android.app.Application;
import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.vacunacionvmobile.modelo.Usuario;
import com.example.vacunacionvmobile.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PerfilViewModel extends AndroidViewModel {
    private MutableLiveData<Usuario> usuario;
    private MutableLiveData<Boolean> cargando;
    private MutableLiveData<Boolean> editando;
    private MutableLiveData<String> textoBoton;
    private MutableLiveData<String> mensaje;
    private Context context;

    public PerfilViewModel(@NonNull Application application) {
        super(application);
        context = application.getApplicationContext();
        usuario = new MutableLiveData<>();
        cargando = new MutableLiveData<>(false);
        editando = new MutableLiveData<>(false);
        textoBoton = new MutableLiveData<>("Editar Perfil");
        mensaje = new MutableLiveData<>();
    }

    public LiveData<Usuario> getUsuario() {
        if (usuario == null) {
            usuario = new MutableLiveData<>();
        }
        return usuario;
    }

    public LiveData<Boolean> getCargando() {
        return cargando;
    }

    public LiveData<Boolean> getEditando() {
        return editando;
    }

    public LiveData<String> getTextoBoton() {
        return textoBoton;
    }

    public LiveData<String> getMensaje() {
        return mensaje;
    }

    public void obtenerPerfil() {
        cargando.setValue(true);
        String token = ApiClient.usarToken(context);

        ApiClient.ServicioVacunacion servicio = ApiClient.getServicio();
        Call<Usuario> call = servicio.getPerfil(token);
        call.enqueue(new Callback<Usuario>() {
            @Override
            public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                cargando.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    usuario.setValue(response.body());
                    ApiClient.guardarUsuario(context, response.body());
                } else {
                    cargarPerfilMock();
                }
            }

            @Override
            public void onFailure(Call<Usuario> call, Throwable t) {
                cargando.setValue(false);
                cargarPerfilMock();
            }
        });
    }

    public void toggleEditarOGuardar(Usuario uNuevo) {
        Boolean actualEditando = editando.getValue() != null ? editando.getValue() : false;

        if (!actualEditando) {
            // Modo edición activado
            editando.setValue(true);
            textoBoton.setValue("Guardar Cambios");
        } else {
            // Guardar cambios
            if (uNuevo == null) return;

            cargando.setValue(true);
            String token = ApiClient.usarToken(context);

            ApiClient.ServicioVacunacion servicio = ApiClient.getServicio();
            Call<Usuario> call = servicio.actualizarPerfil(token, uNuevo);
            call.enqueue(new Callback<Usuario>() {
                @Override
                public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                    cargando.setValue(false);
                    editando.setValue(false);
                    textoBoton.setValue("Editar Perfil");

                    if (response.isSuccessful() && response.body() != null) {
                        usuario.setValue(response.body());
                        ApiClient.guardarUsuario(context, response.body());
                        mensaje.setValue("¡Perfil actualizado con éxito!");
                    } else {
                        // Guardar en cache local
                        usuario.setValue(uNuevo);
                        ApiClient.guardarUsuario(context, uNuevo);
                        mensaje.setValue("Perfil guardado localmente.");
                    }
                }

                @Override
                public void onFailure(Call<Usuario> call, Throwable t) {
                    cargando.setValue(false);
                    editando.setValue(false);
                    textoBoton.setValue("Editar Perfil");

                    usuario.setValue(uNuevo);
                    ApiClient.guardarUsuario(context, uNuevo);
                    mensaje.setValue("Perfil actualizado localmente.");
                }
            });
        }
    }

    private void cargarPerfilMock() {
        Usuario u = ApiClient.obtenerUsuario(context);
        if (u == null) {
            u = new Usuario(
                    1,
                    "Martin",
                    "Lucero Gontero",
                    "38.419.062",
                    "MP-94812",
                    "martin.lucero@salud.gov.ar",
                    "",
                    "Agente Sanitario",
                    "",
                    "+54 266 455-3747"
            );
        }
        usuario.setValue(u);
    }
}
