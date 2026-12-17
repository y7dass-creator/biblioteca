package com.plan.biblioteca.service;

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
import com.plan.biblioteca.service.impl.PrestamoServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("PrestamoService — pruebas unitarias")
class PrestamoServiceTest {

    @Mock
    private PrestamoRepository prestamoRepository;

    @Mock
    private LibroRepository libroRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PrestamoMapper prestamoMapper;

    @InjectMocks
    private PrestamoServiceImpl prestamoService;

    private Libro libro;
    private Usuario usuario;
    private Prestamo prestamo;
    private PrestamoRequestDTO requestDTO;
    private PrestamoResponseDTO responseDTO;

    @BeforeEach
    void setUp() {
        libro = new Libro("Clean Code", "Robert C. Martin", "978-0-13-235088-4", "Prentice Hall", 2008);
        libro.setId(1L);

        usuario = new Usuario("Juan", "Pérez", "juan@example.com");
        usuario.setId(1L);

        LocalDate devolucionPrevista = LocalDate.now().plusDays(14);
        requestDTO = new PrestamoRequestDTO(1L, 1L, devolucionPrevista);

        prestamo = new Prestamo(libro, usuario, LocalDate.now(), devolucionPrevista);
        prestamo.setId(1L);

        responseDTO = new PrestamoResponseDTO(
                1L, 1L, "Clean Code", 1L, "Juan Pérez",
                LocalDate.now(), devolucionPrevista, null, "ACTIVO");
    }

    // ── Registrar préstamos ────────────────────────────────────────────────────

    @Test
    @DisplayName("registrar() crea préstamo y marca libro como no disponible")
    void registrar_libroDisponible_creaPrestamoCorrectamente() {
        when(libroRepository.findById(1L)).thenReturn(Optional.of(libro));
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(prestamoRepository.existsByLibroIdAndEstado(1L, EstadoPrestamo.ACTIVO)).thenReturn(false);
        when(prestamoRepository.save(any(Prestamo.class))).thenReturn(prestamo);
        when(prestamoMapper.toResponse(prestamo)).thenReturn(responseDTO);

        PrestamoResponseDTO resultado = prestamoService.registrar(requestDTO);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getEstado()).isEqualTo("ACTIVO");
        verify(libroRepository).save(libro);
        assertThat(libro.isDisponible()).isFalse();
    }

    @Test
    @DisplayName("registrar() lanza LibroNoDisponibleException si el libro no está disponible")
    void registrar_libroNoDisponible_lanzaExcepcion() {
        libro.setDisponible(false);
        when(libroRepository.findById(1L)).thenReturn(Optional.of(libro));
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        assertThatThrownBy(() -> prestamoService.registrar(requestDTO))
                .isInstanceOf(LibroNoDisponibleException.class);

        verify(prestamoRepository, never()).save(any());
    }

    @Test
    @DisplayName("registrar() lanza LibroNoDisponibleException si ya hay un préstamo activo del libro")
    void registrar_prestamoActivoExistente_lanzaExcepcion() {
        when(libroRepository.findById(1L)).thenReturn(Optional.of(libro));
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(prestamoRepository.existsByLibroIdAndEstado(1L, EstadoPrestamo.ACTIVO)).thenReturn(true);

        assertThatThrownBy(() -> prestamoService.registrar(requestDTO))
                .isInstanceOf(LibroNoDisponibleException.class);
    }

    @Test
    @DisplayName("registrar() lanza RecursoNoEncontradoException si el libro no existe")
    void registrar_libroInexistente_lanzaExcepcion() {
        when(libroRepository.findById(99L)).thenReturn(Optional.empty());
        PrestamoRequestDTO dtoConIdInvalido = new PrestamoRequestDTO(99L, 1L, LocalDate.now().plusDays(14));

        assertThatThrownBy(() -> prestamoService.registrar(dtoConIdInvalido))
                .isInstanceOf(RecursoNoEncontradoException.class);
    }

    // ── Devoluciones ───────────────────────────────────────────────────────────

    @Test
    @DisplayName("registrarDevolucion() cambia estado a DEVUELTO y libera el libro")
    void registrarDevolucion_prestamoActivo_devuelveLibro() {
        PrestamoResponseDTO devueltoResponse = new PrestamoResponseDTO(
                1L, 1L, "Clean Code", 1L, "Juan Pérez",
                LocalDate.now(), LocalDate.now().plusDays(14), LocalDate.now(), "DEVUELTO");

        when(prestamoRepository.findById(1L)).thenReturn(Optional.of(prestamo));
        when(prestamoRepository.save(prestamo)).thenReturn(prestamo);
        when(prestamoMapper.toResponse(prestamo)).thenReturn(devueltoResponse);

        PrestamoResponseDTO resultado = prestamoService.registrarDevolucion(1L);

        assertThat(resultado.getEstado()).isEqualTo("DEVUELTO");
        assertThat(libro.isDisponible()).isTrue();
        verify(libroRepository).save(libro);
    }

    @Test
    @DisplayName("registrarDevolucion() lanza PrestamoInvalidoException si ya fue devuelto")
    void registrarDevolucion_prestamoYaDevuelto_lanzaExcepcion() {
        prestamo.setEstado(EstadoPrestamo.DEVUELTO);
        when(prestamoRepository.findById(1L)).thenReturn(Optional.of(prestamo));

        assertThatThrownBy(() -> prestamoService.registrarDevolucion(1L))
                .isInstanceOf(PrestamoInvalidoException.class)
                .hasMessageContaining("ya fue devuelto");
    }

    @Test
    @DisplayName("registrarDevolucion() lanza RecursoNoEncontradoException si el préstamo no existe")
    void registrarDevolucion_prestamoInexistente_lanzaExcepcion() {
        when(prestamoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> prestamoService.registrarDevolucion(99L))
                .isInstanceOf(RecursoNoEncontradoException.class);
    }
}
