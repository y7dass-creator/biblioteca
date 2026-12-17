package com.plan.biblioteca.exception;

/**
 * Se lanza cuando no se encuentra un recurso solicitado en la base de datos.
 */
public class RecursoNoEncontradoException extends RuntimeException {

    private final String recurso;
    private final Object identificador;

    public RecursoNoEncontradoException(String recurso, Object identificador) {
        super(recurso + " no encontrado con identificador: " + identificador);
        this.recurso = recurso;
        this.identificador = identificador;
    }

    public String getRecurso() { return recurso; }
    public Object getIdentificador() { return identificador; }
}
