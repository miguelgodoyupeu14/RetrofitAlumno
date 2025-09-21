package com.cavanosa.crudretrofitapp.model;

import androidx.annotation.NonNull;
import java.io.Serializable;

public class Alumno implements Serializable {

    private int id;
    private String nombres;
    private String apellidos;
    private String correo;

    public Alumno() {
    }

    public Alumno(int id, String nombres,String apellidos, String correo) {
        this.id = id;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @NonNull
    @Override
    public String toString() {
        return "Id: " + id + ", Nombres: " + nombres + ", Apellidos: " + apellidos + ", Correo: " + correo;
    }
}
