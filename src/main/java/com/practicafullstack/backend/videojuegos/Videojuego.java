package com.practicafullstack.backend.videojuegos;

import java.time.LocalDate;

public class Videojuego {
    private Long id;
    private String titulo;
    private String genero;
    private LocalDate fechaLanzamiento;

    public Videojuego(Long id, String titulo, String genero, LocalDate fechaLanzamiento){
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public Videojuego() {

    }

    //getters
    public Long getId(){
        return this.id;
    }

    public String getTitulo(){
        return this.titulo;
    }

    public String getGenero(){
        return this.genero;
    }
    public LocalDate getFechaLanzamiento(){
        return this.fechaLanzamiento;
    }

    //setters
    public void setId(Long id){
        this.id = id;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;

    }

    public void setGenero(String genero){
        this.genero = genero;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento){
        this.fechaLanzamiento = fechaLanzamiento;
    }


}
