package com.plan.biblioteca.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ErrorResponseDTO {

    private int status;
    private String error;
    private String mensaje;
    private LocalDateTime timestamp;
    private List<String> detalles;

    public ErrorResponseDTO() {
        this.timestamp = LocalDateTime.now();
    }

    public ErrorResponseDTO(int status, String error, String mensaje) {
        this();
        this.status = status;
        this.error = error;
        this.mensaje = mensaje;
    }

    public ErrorResponseDTO(int status, String error, String mensaje, List<String> detalles) {
        this(status, error, mensaje);
        this.detalles = detalles;
    }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public List<String> getDetalles() { return detalles; }
    public void setDetalles(List<String> detalles) { this.detalles = detalles; }
}
