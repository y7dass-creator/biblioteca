package com.plan.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class LibroRequestDTO {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 255)
    private String titulo;

    @NotBlank(message = "El autor es obligatorio")
    @Size(max = 255)
    private String autor;

    @NotBlank(message = "El ISBN es obligatorio")
    @Size(max = 20)
    private String isbn;

    @Size(max = 255)
    private String editorial;

    @Positive(message = "El año de publicación debe ser un número positivo")
    private Integer anioPublicacion;

    public LibroRequestDTO() {}

    public LibroRequestDTO(String titulo, String autor, String isbn, String editorial, Integer anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.editorial = editorial;
        this.anioPublicacion = anioPublicacion;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }

    public Integer getAnioPublicacion() { return anioPublicacion; }
    public void setAnioPublicacion(Integer anioPublicacion) { this.anioPublicacion = anioPublicacion; }
}
