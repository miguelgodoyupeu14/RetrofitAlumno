package com.cavanosa.crudretrofitapp.interfaces;

import com.cavanosa.crudretrofitapp.dto.AlumnoDto;
import com.cavanosa.crudretrofitapp.model.Alumno;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
public interface CRUDInterfaceAlumno {
    @GET("api/v1/alumnos")
    Call<List<Alumno>> getAll();

    @GET("api/v1/alumnos/{id}")
    Call<Alumno> getOne(@Path("id") int id);

    @POST("api/v1/alumnos")
    Call<Alumno> create(@Body AlumnoDto dto);

    @PUT("api/v1/alumnos/{id}")
    Call<Alumno> edit(@Path("id") int id, @Body AlumnoDto dto);

    @DELETE("api/v1/alumnos/{id}")
    Call<Alumno> delete(@Path("id") int id);
}
