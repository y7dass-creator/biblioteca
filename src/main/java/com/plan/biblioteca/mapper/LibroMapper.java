package com.plan.biblioteca.mapper;

import com.plan.biblioteca.dto.LibroRequestDTO;
import com.plan.biblioteca.dto.LibroResponseDTO;
import com.plan.biblioteca.model.Libro;
import org.springframework.stereotype.Component;

/**
 * Convierte entre la entidad {@link Libro} y sus DTOs (ABSTRACCIÓN: oculta
 * los detalles de mapeo a las capas superiores).
 */
@Component
public class LibroMapper {

    public Libro toEntity(LibroRequestDTO dto) {
        return new Libro(
                dto.getTitulo(),
                dto.getAutor(),
                dto.getIsbn(),
                dto.getEditorial(),
                dto.getAnioPublicacion()
        );
    }

    public LibroResponseDTO toResponse(Libro libro) {
        return new LibroResponseDTO(
                libro.getId(),
                libro.getTitulo(),
                libro.getAutor(),
                libro.getIsbn(),
                libro.getEditorial(),
                libro.getAnioPublicacion(),
                libro.isDisponible()
        );
    }

    public void actualizarDesdeDTO(LibroRequestDTO dto, Libro libro) {
        libro.setTitulo(dto.getTitulo());
        libro.setAutor(dto.getAutor());
        libro.setIsbn(dto.getIsbn());
        libro.setEditorial(dto.getEditorial());
        libro.setAnioPublicacion(dto.getAnioPublicacion());
    }
}
