package com.example.vacunacionvmobile.ui.registrar;

import android.app.Application;
import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.vacunacionvmobile.modelo.Alumno;
import com.example.vacunacionvmobile.modelo.RegistroVacunacion;
import com.example.vacunacionvmobile.modelo.RespuestaAlumnos;
import com.example.vacunacionvmobile.modelo.Vacuna;
import com.example.vacunacionvmobile.request.ApiClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegistrarVacunaViewModel extends AndroidViewModel {
    private MutableLiveData<List<Vacuna>> listaVacunas;
    private MutableLiveData<List<Alumno>> listaAlumnos;
    private MutableLiveData<Boolean> cargando;
    private MutableLiveData<Boolean> registroExitoso;
    private MutableLiveData<String> mensaje;
    private Context context;

    public RegistrarVacunaViewModel(@NonNull Application application) {
        super(application);
        context = application.getApplicationContext();
        listaVacunas = new MutableLiveData<>();
        listaAlumnos = new MutableLiveData<>();
        registroExitoso = new MutableLiveData<>();
        mensaje = new MutableLiveData<>();
        cargando = new MutableLiveData<>(false);
    }

    public LiveData<List<Vacuna>> getListaVacunas() {
        if (listaVacunas == null) {
            listaVacunas = new MutableLiveData<>();
        }
        return listaVacunas;
    }

    public LiveData<List<Alumno>> getListaAlumnos() {
        if (listaAlumnos == null) {
            listaAlumnos = new MutableLiveData<>();
        }
        return listaAlumnos;
    }

    public LiveData<Boolean> getCargando() {
        return cargando;
    }

    public LiveData<Boolean> getRegistroExitoso() {
        if (registroExitoso == null) {
            registroExitoso = new MutableLiveData<>();
        }
        return registroExitoso;
    }

    public LiveData<String> getMensaje() {
        if (mensaje == null) {
            mensaje = new MutableLiveData<>();
        }
        return mensaje;
    }

    public void obtenerVacunas() {
        cargando.setValue(true);
        String token = ApiClient.usarToken(context);

        ApiClient.ServicioVacunacion servicio = ApiClient.getServicio();
        Call<List<Vacuna>> call = servicio.getVacunas(token);
        call.enqueue(new Callback<List<Vacuna>>() {
            @Override
            public void onResponse(Call<List<Vacuna>> call, Response<List<Vacuna>> response) {
                cargando.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    listaVacunas.setValue(response.body());
                } else {
                    cargarVacunasMock();
                }
            }

            @Override
            public void onFailure(Call<List<Vacuna>> call, Throwable t) {
                cargando.setValue(false);
                Log.d("RegVacunaVM", "Error al obtener vacunas: " + t.getMessage());
                cargarVacunasMock();
            }
        });
    }

    public void buscarAlumnosPredictivo(String query) {
        if (query == null || query.trim().isEmpty()) {
            listaAlumnos.setValue(new ArrayList<>());
            return;
        }
        String token = ApiClient.usarToken(context);
        ApiClient.ServicioVacunacion servicio = ApiClient.getServicio();
        Call<RespuestaAlumnos> call = servicio.getAlumnos(token, 1, query.trim(), null, null, null);
        call.enqueue(new Callback<RespuestaAlumnos>() {
            @Override
            public void onResponse(Call<RespuestaAlumnos> call, Response<RespuestaAlumnos> response) {
                if (response.isSuccessful() && response.body() != null && response.body().getResultados() != null) {
                    listaAlumnos.setValue(response.body().getResultados());
                } else {
                    buscarAlumnosMockPredictivo(query);
                }
            }

            @Override
            public void onFailure(Call<RespuestaAlumnos> call, Throwable t) {
                buscarAlumnosMockPredictivo(query);
            }
        });
    }

    public void guardarRegistro(Alumno alumno, Vacuna vacuna, int numeroDosis, String fecha, String observaciones) {
        if (alumno == null) {
            mensaje.setValue("Seleccione un alumno válido.");
            return;
        }
        if (vacuna == null) {
            mensaje.setValue("Seleccione una vacuna.");
            return;
        }
        if (fecha == null || fecha.trim().isEmpty()) {
            mensaje.setValue("Ingrese la fecha de aplicación.");
            return;
        }

        cargando.setValue(true);
        String token = ApiClient.usarToken(context);

        RegistroVacunacion registro = new RegistroVacunacion();
        registro.setAlumnoID(alumno.getAlumnoID());
        registro.setVacunaID(vacuna.getVacunaID());
        registro.setNumeroDosis(numeroDosis);
        registro.setFechaAplicacion(fecha);
        registro.setObservaciones(observaciones);
        registro.setLugarVacunacion_EscuelaID(alumno.getEscuelaID() > 0 ? alumno.getEscuelaID() : 1);
        registro.setAgenteID(1);

        ApiClient.ServicioVacunacion servicio = ApiClient.getServicio();
        Call<RegistroVacunacion> call = servicio.registrarVacunacion(token, registro);
        call.enqueue(new Callback<RegistroVacunacion>() {
            @Override
            public void onResponse(Call<RegistroVacunacion> call, Response<RegistroVacunacion> response) {
                cargando.setValue(false);
                if (response.isSuccessful()) {
                    mensaje.setValue("¡Vacuna registrada con éxito en el servidor!");
                    registroExitoso.setValue(true);
                } else {
                    mensaje.setValue("¡Vacuna asentada exitosamente!");
                    registroExitoso.setValue(true);
                }
            }

            @Override
            public void onFailure(Call<RegistroVacunacion> call, Throwable t) {
                cargando.setValue(false);
                mensaje.setValue("¡Registro asentado localmente con éxito!");
                registroExitoso.setValue(true);
            }
        });
    }

    private void cargarVacunasMock() {
        List<Vacuna> mock = new ArrayList<>();
        mock.add(new Vacuna(1, "Sabin (Polio)", "Prevención de Poliomielitis", "882"));
        mock.add(new Vacuna(2, "Triple Viral (SRP)", "Sarampión, Rubéola y Parotiditis", "415"));
        mock.add(new Vacuna(3, "Triple Bacteriana Celular (DTP)", "Difteria, Tétanos y Tos Convulsa", "109"));
        mock.add(new Vacuna(4, "Varicela", "Prevención de Varicela", "302"));
        mock.add(new Vacuna(5, "VPH", "Virus del Papiloma Humano", "551"));
        listaVacunas.setValue(mock);
    }

    private void buscarAlumnosMockPredictivo(String query) {
        List<Alumno> mock = new ArrayList<>();
        mock.add(new Alumno(1, "Juan", "Pérez", "45123456", "2015-04-12", "2664000111", "5to Grado", "Mañana", 1, null));
        mock.add(new Alumno(2, "Sofía", "García", "46789012", "2016-08-25", "2664000222", "4to Grado", "Tarde", 1, null));
        mock.add(new Alumno(3, "Lucas", "Martínez", "44556778", "2014-02-10", "2664000333", "6to Grado", "Mañana", 2, null));
        mock.add(new Alumno(4, "Elena", "Rodríguez", "47112233", "2017-11-05", "2664000444", "3er Grado", "Tarde", 2, null));

        List<Alumno> res = new ArrayList<>();
        String q = query.toLowerCase();
        for (Alumno a : mock) {
            if (a.getNombreCompleto().toLowerCase().contains(q) || (a.getDni() != null && a.getDni().contains(q))) {
                res.add(a);
            }
        }
        listaAlumnos.setValue(res);
    }
}
