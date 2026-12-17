package com.plan.biblioteca.mapper;

import com.plan.biblioteca.dto.PrestamoResponseDTO;
import com.plan.biblioteca.model.Prestamo;
import org.springframework.stereotype.Component;

/**
 * Convierte entre la entidad {@link Prestamo} y sus DTOs.
 * Evita serialización circular extrayendo solo los campos necesarios.
 */
@Component
public class PrestamoMapper {

    public PrestamoResponseDTO toResponse(Prestamo prestamo) {
        String nombreCompleto = prestamo.getUsuario().getNombre()
                + " " + prestamo.getUsuario().getApellido();

        return new PrestamoResponseDTO(
                prestamo.getId(),
                prestamo.getLibro().getId(),
                prestamo.getLibro().getTitulo(),
                prestamo.getUsuario().getId(),
                nombreCompleto,
                prestamo.getFechaPrestamo(),
                prestamo.getFechaDevolucionPrevista(),
                prestamo.getFechaDevolucionReal(),
                prestamo.getEstado().name()
        );
    }
}
