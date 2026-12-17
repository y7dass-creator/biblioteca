package com.plan.biblioteca.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

/**
 * Clase abstracta base que encapsula la clave primaria común a todas las
 * entidades del dominio (ABSTRACCIÓN + HERENCIA).
 */
@MappedSuperclass
public abstract class EntidadBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected EntidadBase() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Representación textual de la entidad (POLIMORFISMO — cada subclase lo sobreescribe).
     */
    @Override
    public abstract String toString();
}
