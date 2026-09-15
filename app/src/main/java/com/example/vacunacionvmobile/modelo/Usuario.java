package com.example.vacunacionvmobile.modelo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Usuario implements Serializable {
    @SerializedName(value = "usuarioID", alternate = {"UsuarioID", "id", "Id", "ID"})
    private int usuarioID;

    @SerializedName(value = "nombre", alternate = {"Nombre"})
    private String nombre;

    @SerializedName(value = "apellido", alternate = {"Apellido"})
    private String apellido;

    @SerializedName(value = "dni", alternate = {"DNI", "Dni"})
    private String dni;

    @SerializedName(value = "matricula", alternate = {"Matricula"})
    private String matricula;

    @SerializedName(value = "email", alternate = {"Email"})
    private String email;

    @SerializedName(value = "passwordHash", alternate = {"PasswordHash"})
    private String passwordHash;

    @SerializedName(value = "rol", alternate = {"Rol"})
    private String rol;

    @SerializedName(value = "avatarURL", alternate = {"AvatarURL", "avatarUrl"})
    private String avatarURL;

    @SerializedName(value = "telefono", alternate = {"Telefono"})
    private String telefono;

    public Usuario() {}

    public Usuario(int usuarioID, String nombre, String apellido, String dni, String matricula, String email, String passwordHash, String rol, String avatarURL, String telefono) {
        this.usuarioID = usuarioID;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.matricula = matricula;
        this.email = email;
        this.passwordHash = passwordHash;
        this.rol = rol;
        this.avatarURL = avatarURL;
        this.telefono = telefono;
    }

    public int getUsuarioID() {
        return usuarioID;
    }

    public void setUsuarioID(int usuarioID) {
        this.usuarioID = usuarioID;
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

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getAvatarURL() {
        return avatarURL;
    }

    public void setAvatarURL(String avatarURL) {
        this.avatarURL = avatarURL;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getNombreCompleto() {
        return (nombre != null ? nombre : "") + " " + (apellido != null ? apellido : "");
    }
}
