package com.plan.biblioteca.dto;

import java.time.LocalDate;

public class PrestamoResponseDTO {

    private Long id;
    private Long libroId;
    private String libroTitulo;
    private Long usuarioId;
    private String usuarioNombreCompleto;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucionPrevista;
    private LocalDate fechaDevolucionReal;
    private String estado;

    public PrestamoResponseDTO() {}

    public PrestamoResponseDTO(Long id, Long libroId, String libroTitulo,
                                Long usuarioId, String usuarioNombreCompleto,
                                LocalDate fechaPrestamo, LocalDate fechaDevolucionPrevista,
                                LocalDate fechaDevolucionReal, String estado) {
        this.id = id;
        this.libroId = libroId;
        this.libroTitulo = libroTitulo;
        this.usuarioId = usuarioId;
        this.usuarioNombreCompleto = usuarioNombreCompleto;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucionPrevista = fechaDevolucionPrevista;
        this.fechaDevolucionReal = fechaDevolucionReal;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getLibroId() { return libroId; }
    public void setLibroId(Long libroId) { this.libroId = libroId; }

    public String getLibroTitulo() { return libroTitulo; }
    public void setLibroTitulo(String libroTitulo) { this.libroTitulo = libroTitulo; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public String getUsuarioNombreCompleto() { return usuarioNombreCompleto; }
    public void setUsuarioNombreCompleto(String usuarioNombreCompleto) {
        this.usuarioNombreCompleto = usuarioNombreCompleto;
    }

    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(LocalDate fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }

    public LocalDate getFechaDevolucionPrevista() { return fechaDevolucionPrevista; }
    public void setFechaDevolucionPrevista(LocalDate fechaDevolucionPrevista) {
        this.fechaDevolucionPrevista = fechaDevolucionPrevista;
    }

    public LocalDate getFechaDevolucionReal() { return fechaDevolucionReal; }
    public void setFechaDevolucionReal(LocalDate fechaDevolucionReal) {
        this.fechaDevolucionReal = fechaDevolucionReal;
    }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
