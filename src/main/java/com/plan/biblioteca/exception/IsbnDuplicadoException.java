package com.plan.biblioteca.exception;

/**
 * Se lanza cuando se intenta registrar un libro con un ISBN ya existente.
 */
public class IsbnDuplicadoException extends RuntimeException {

    public IsbnDuplicadoException(String isbn) {
        super("Ya existe un libro con el ISBN: " + isbn);
    }
}
