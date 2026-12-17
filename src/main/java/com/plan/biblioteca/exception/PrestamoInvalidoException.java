package com.plan.biblioteca.exception;

/**
 * Se lanza cuando una operación de préstamo viola las reglas de negocio.
 */
public class PrestamoInvalidoException extends RuntimeException {

    public PrestamoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
