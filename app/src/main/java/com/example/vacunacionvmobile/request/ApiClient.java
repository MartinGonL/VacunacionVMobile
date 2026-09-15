package com.example.vacunacionvmobile.request;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.vacunacionvmobile.modelo.Alumno;
import com.example.vacunacionvmobile.modelo.Escuela;
import com.example.vacunacionvmobile.modelo.RegistroVacunacion;
import com.example.vacunacionvmobile.modelo.RespuestaAlumnos;
import com.example.vacunacionvmobile.modelo.Usuario;
import com.example.vacunacionvmobile.modelo.Vacuna;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.List;

import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public class ApiClient {
    // 10.0.2.2 es la IP asignada por el emulador de Android para acceder al localhost de tu PC
    public final static String BASE_URL = "http://10.0.2.2:5000/";

    public static ServicioVacunacion getServicio() {
        Gson gson = new GsonBuilder().setLenient().create();
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(ScalarsConverterFactory.create())
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build();

        return retrofit.create(ServicioVacunacion.class);
    }

    public interface ServicioVacunacion {

        @POST("api/Login")
        Call<LoginResponse> login(@Body LoginRequest loginRequest);

        @FormUrlEncoded
        @POST("api/Login/login")
        Call<String> loginForm(@Field("Email") String email, @Field("Password") String password);

        @GET("api/Usuarios/perfil")
        Call<Usuario> getPerfil(@Header("Authorization") String token);

        @PUT("api/Usuarios/editar")
        Call<Usuario> actualizarPerfil(@Header("Authorization") String token, @Body Usuario usuario);

        @GET("api/Escuelas")
        Call<List<Escuela>> getEscuelas(@Header("Authorization") String token);

        @GET("api/Escuelas/buscar")
        Call<List<Escuela>> buscarEscuelas(@Header("Authorization") String token, @Query("q") String query);

        @GET("api/Alumnos")
        Call<RespuestaAlumnos> getAlumnos(
                @Header("Authorization") String token,
                @Query("pagina") int pagina,
                @Query("q") String q,
                @Query("escuelaId") Integer escuelaId,
                @Query("turno") String turno,
                @Query("grado") String grado
        );

        @GET("api/Vacunas")
        Call<List<Vacuna>> getVacunas(@Header("Authorization") String token);

        @GET("api/RegistrosVacunacion/alumno/{alumnoId}")
        Call<List<RegistroVacunacion>> getRegistrosPorAlumno(
                @Header("Authorization") String token,
                @Path("alumnoId") int alumnoId
        );

        @POST("api/RegistrosVacunacion")
        Call<RegistroVacunacion> registrarVacunacion(
                @Header("Authorization") String token,
                @Body RegistroVacunacion registro
        );
    }

    public static void crearToken(Context context, String token) {
        SharedPreferences sp = context.getSharedPreferences("token.xml", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        if (!token.startsWith("Bearer ")) {
            token = "Bearer " + token;
        }
        editor.putString("token", token);
        editor.apply();
    }

    public static String usarToken(Context context) {
        SharedPreferences sp = context.getSharedPreferences("token.xml", Context.MODE_PRIVATE);
        return sp.getString("token", null);
    }

    public static void eliminarToken(Context context) {
        SharedPreferences sp = context.getSharedPreferences("token.xml", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.remove("token");
        editor.remove("usuario_cache");
        editor.apply();
    }

    public static void guardarUsuario(Context context, Usuario usuario) {
        if (usuario == null) return;
        SharedPreferences sp = context.getSharedPreferences("token.xml", Context.MODE_PRIVATE);
        sp.edit().putString("usuario_cache", new Gson().toJson(usuario)).apply();
    }

    public static Usuario obtenerUsuario(Context context) {
        SharedPreferences sp = context.getSharedPreferences("token.xml", Context.MODE_PRIVATE);
        String json = sp.getString("usuario_cache", null);
        if (json != null) {
            return new Gson().fromJson(json, Usuario.class);
        }
        return null;
    }
}
