package com.example.library.network;

import com.example.library.model.Estudiante;
import com.example.library.model.Libro;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {

    // RUTA PARA LIBROS
    @GET("libros")
    Call<List<Libro>> getAllLibros();

    @POST("libros")
    Call<Libro> saveLibro(@Body Libro libro);

    // RUTA PARA ESTUDIANTES
    @GET("estudiantes")
    Call<List<Estudiante>> getAllEstudiantes();

    @POST("estudiantes")
    Call<Estudiante> saveEstudiante(@Body Estudiante estudiante);
}
