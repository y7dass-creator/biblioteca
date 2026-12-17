package com.plan.biblioteca.service.impl;

import com.plan.biblioteca.dto.PrestamoRequestDTO;
import com.plan.biblioteca.dto.PrestamoResponseDTO;
import com.plan.biblioteca.exception.LibroNoDisponibleException;
import com.plan.biblioteca.exception.PrestamoInvalidoException;
import com.plan.biblioteca.exception.RecursoNoEncontradoException;
import com.plan.biblioteca.mapper.PrestamoMapper;
import com.plan.biblioteca.model.EstadoPrestamo;
import com.plan.biblioteca.model.Libro;
import com.plan.biblioteca.model.Prestamo;
import com.plan.biblioteca.model.Usuario;
import com.plan.biblioteca.repository.LibroRepository;
import com.plan.biblioteca.repository.PrestamoRepository;
import com.plan.biblioteca.repository.UsuarioRepository;
import com.plan.biblioteca.service.PrestamoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación concreta de {@link PrestamoService}.
 * Usa @Transactional para garantizar consistencia al modificar tanto el
 * préstamo como la disponibilidad del libro en la misma unidad de trabajo.
 */
@Service
@Transactional
public class PrestamoServiceImpl implements PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final LibroRepository libroRepository;
    private final UsuarioRepository usuarioRepository;
    private final PrestamoMapper prestamoMapper;

    public PrestamoServiceImpl(PrestamoRepository prestamoRepository,
                                LibroRepository libroRepository,
                                UsuarioRepository usuarioRepository,
                                PrestamoMapper prestamoMapper) {
        this.prestamoRepository = prestamoRepository;
        this.libroRepository = libroRepository;
        this.usuarioRepository = usuarioRepository;
        this.prestamoMapper = prestamoMapper;
    }

    @Override
    public PrestamoResponseDTO registrar(PrestamoRequestDTO dto) {
        Libro libro = libroRepository.findById(dto.getLibroId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro", dto.getLibroId()));

        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario", dto.getUsuarioId()));

        if (!libro.isDisponible()) {
            throw new LibroNoDisponibleException(libro.getId());
        }

        if (prestamoRepository.existsByLibroIdAndEstado(libro.getId(), EstadoPrestamo.ACTIVO)) {
            throw new LibroNoDisponibleException(
                    "El libro '" + libro.getTitulo() + "' ya tiene un préstamo activo");
        }

        libro.setDisponible(false);
        libroRepository.save(libro);

        Prestamo prestamo = new Prestamo(libro, usuario, LocalDate.now(), dto.getFechaDevolucionPrevista());
        Prestamo guardado = prestamoRepository.save(prestamo);

        return prestamoMapper.toResponse(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponseDTO> consultarTodos() {
        return prestamoRepository.findAll()
                .stream()
                .map(prestamoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public PrestamoResponseDTO consultarPorId(Long id) {
        Prestamo prestamo = obtenerPrestamoPorId(id);
        return prestamoMapper.toResponse(prestamo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponseDTO> consultarActivos() {
        return prestamoRepository.findByEstado(EstadoPrestamo.ACTIVO)
                .stream()
                .map(prestamoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponseDTO> consultarPorUsuario(Long usuarioId) {
        if (!usuarioRepository.existsById(usuarioId)) {
            throw new RecursoNoEncontradoException("Usuario", usuarioId);
        }
        return prestamoRepository.findByUsuarioId(usuarioId)
                .stream()
                .map(prestamoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PrestamoResponseDTO registrarDevolucion(Long prestamoId) {
        Prestamo prestamo = obtenerPrestamoPorId(prestamoId);

        if (prestamo.getEstado() == EstadoPrestamo.DEVUELTO) {
            throw new PrestamoInvalidoException(
                    "El préstamo con id " + prestamoId + " ya fue devuelto anteriormente");
        }

        prestamo.setEstado(EstadoPrestamo.DEVUELTO);
        prestamo.setFechaDevolucionReal(LocalDate.now());

        Libro libro = prestamo.getLibro();
        libro.setDisponible(true);
        libroRepository.save(libro);

        return prestamoMapper.toResponse(prestamoRepository.save(prestamo));
    }

    // ── Método privado de soporte ──────────────────────────────────────────────

    private Prestamo obtenerPrestamoPorId(Long id) {
        return prestamoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Prestamo", id));
    }
}
