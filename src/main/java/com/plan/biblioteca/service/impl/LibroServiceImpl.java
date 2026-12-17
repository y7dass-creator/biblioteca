package com.plan.biblioteca.service.impl;

import com.plan.biblioteca.dto.LibroRequestDTO;
import com.plan.biblioteca.dto.LibroResponseDTO;
import com.plan.biblioteca.exception.IsbnDuplicadoException;
import com.plan.biblioteca.exception.PrestamoInvalidoException;
import com.plan.biblioteca.exception.RecursoNoEncontradoException;
import com.plan.biblioteca.mapper.LibroMapper;
import com.plan.biblioteca.model.Libro;
import com.plan.biblioteca.repository.LibroRepository;
import com.plan.biblioteca.service.LibroService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación concreta de {@link LibroService}.
 * Demuestra POLIMORFISMO al implementar la interfaz, y ENCAPSULAMIENTO
 * al delegar las transformaciones al mapper y la persistencia al repositorio.
 */
@Service
@Transactional
public class LibroServiceImpl implements LibroService {

    private final LibroRepository libroRepository;
    private final LibroMapper libroMapper;

    public LibroServiceImpl(LibroRepository libroRepository, LibroMapper libroMapper) {
        this.libroRepository = libroRepository;
        this.libroMapper = libroMapper;
    }

    @Override
    public LibroResponseDTO registrar(LibroRequestDTO dto) {
        if (libroRepository.findByIsbn(dto.getIsbn()).isPresent()) {
            throw new IsbnDuplicadoException(dto.getIsbn());
        }
        Libro libro = libroMapper.toEntity(dto);
        Libro guardado = libroRepository.save(libro);
        return libroMapper.toResponse(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LibroResponseDTO> consultarTodos() {
        return libroRepository.findAll()
                .stream()
                .map(libroMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public LibroResponseDTO consultarPorId(Long id) {
        Libro libro = obtenerLibroPorId(id);
        return libroMapper.toResponse(libro);
    }

    @Override
    public LibroResponseDTO actualizar(Long id, LibroRequestDTO dto) {
        Libro libro = obtenerLibroPorId(id);

        // Si el ISBN cambia, verificar que el nuevo no exista en otro registro
        if (!libro.getIsbn().equals(dto.getIsbn())) {
            libroRepository.findByIsbn(dto.getIsbn()).ifPresent(existente -> {
                if (!existente.getId().equals(id)) {
                    throw new IsbnDuplicadoException(dto.getIsbn());
                }
            });
        }

        libroMapper.actualizarDesdeDTO(dto, libro);
        Libro actualizado = libroRepository.save(libro);
        return libroMapper.toResponse(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        Libro libro = obtenerLibroPorId(id);
        if (libroRepository.tienePrestamoActivo(id)) {
            throw new PrestamoInvalidoException(
                    "No se puede eliminar el libro '" + libro.getTitulo() + "' porque tiene préstamos activos");
        }
        libroRepository.delete(libro);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LibroResponseDTO> buscarPorTitulo(String titulo) {
        return libroRepository.findByTituloContainingIgnoreCase(titulo)
                .stream()
                .map(libroMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LibroResponseDTO> buscarPorAutor(String autor) {
        return libroRepository.findByAutorContainingIgnoreCase(autor)
                .stream()
                .map(libroMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public LibroResponseDTO consultarDisponibilidad(Long id) {
        return libroMapper.toResponse(obtenerLibroPorId(id));
    }

    // ── Método privado de soporte ──────────────────────────────────────────────

    private Libro obtenerLibroPorId(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro", id));
    }
}
