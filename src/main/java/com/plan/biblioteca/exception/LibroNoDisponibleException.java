package com.plan.biblioteca.exception;

/**
 * Se lanza cuando se intenta prestar un libro que no está disponible.
 */
public class LibroNoDisponibleException extends RuntimeException {

    public LibroNoDisponibleException(Long libroId) {
        super("El libro con id " + libroId + " no está disponible para préstamo");
    }

    public LibroNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}
