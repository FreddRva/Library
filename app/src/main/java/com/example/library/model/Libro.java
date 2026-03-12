package com.example.library.model;

public class Libro {
    private int id;
    private String titulo;
    private String autor;
    private String categoria;
    private int disponible; // 1 for true, 0 for false

    public Libro() {}

    public Libro(int id, String titulo, String autor, String categoria, int disponible) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.disponible = disponible;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public int getDisponible() { return disponible; }
    public void setDisponible(int disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return titulo;
    }
}
