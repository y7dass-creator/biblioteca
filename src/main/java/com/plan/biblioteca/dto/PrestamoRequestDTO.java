package com.plan.biblioteca.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class PrestamoRequestDTO {

    @NotNull(message = "El ID del libro es obligatorio")
    @Positive(message = "El ID del libro debe ser positivo")
    private Long libroId;

    @NotNull(message = "El ID del usuario es obligatorio")
    @Positive(message = "El ID del usuario debe ser positivo")
    private Long usuarioId;

    @NotNull(message = "La fecha de devolución prevista es obligatoria")
    @Future(message = "La fecha de devolución prevista debe ser una fecha futura")
    private LocalDate fechaDevolucionPrevista;

    public PrestamoRequestDTO() {}

    public PrestamoRequestDTO(Long libroId, Long usuarioId, LocalDate fechaDevolucionPrevista) {
        this.libroId = libroId;
        this.usuarioId = usuarioId;
        this.fechaDevolucionPrevista = fechaDevolucionPrevista;
    }

    public Long getLibroId() { return libroId; }
    public void setLibroId(Long libroId) { this.libroId = libroId; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public LocalDate getFechaDevolucionPrevista() { return fechaDevolucionPrevista; }
    public void setFechaDevolucionPrevista(LocalDate fechaDevolucionPrevista) {
        this.fechaDevolucionPrevista = fechaDevolucionPrevista;
    }
}
