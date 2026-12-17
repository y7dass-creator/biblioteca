package com.plan.biblioteca.service;

import com.plan.biblioteca.dto.LibroRequestDTO;
import com.plan.biblioteca.dto.LibroResponseDTO;
import com.plan.biblioteca.exception.IsbnDuplicadoException;
import com.plan.biblioteca.exception.PrestamoInvalidoException;
import com.plan.biblioteca.exception.RecursoNoEncontradoException;
import com.plan.biblioteca.mapper.LibroMapper;
import com.plan.biblioteca.model.Libro;
import com.plan.biblioteca.repository.LibroRepository;
import com.plan.biblioteca.service.impl.LibroServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("LibroService — pruebas unitarias")
class LibroServiceTest {

    @Mock
    private LibroRepository libroRepository;

    @Mock
    private LibroMapper libroMapper;

    @InjectMocks
    private LibroServiceImpl libroService;

    private LibroRequestDTO requestDTO;
    private Libro libro;
    private LibroResponseDTO responseDTO;

    @BeforeEach
    void setUp() {
        requestDTO = new LibroRequestDTO("Clean Code", "Robert C. Martin", "978-0-13-235088-4", "Prentice Hall", 2008);
        libro = new Libro("Clean Code", "Robert C. Martin", "978-0-13-235088-4", "Prentice Hall", 2008);
        libro.setId(1L);
        responseDTO = new LibroResponseDTO(1L, "Clean Code", "Robert C. Martin", "978-0-13-235088-4", "Prentice Hall", 2008, true);
    }

    // ── Registrar libros ───────────────────────────────────────────────────────

    @Test
    @DisplayName("registrar() guarda un libro nuevo y retorna su DTO")
    void registrar_libroNuevo_retornaDTO() {
        when(libroRepository.findByIsbn(anyString())).thenReturn(Optional.empty());
        when(libroMapper.toEntity(requestDTO)).thenReturn(libro);
        when(libroRepository.save(libro)).thenReturn(libro);
        when(libroMapper.toResponse(libro)).thenReturn(responseDTO);

        LibroResponseDTO resultado = libroService.registrar(requestDTO);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getIsbn()).isEqualTo("978-0-13-235088-4");
        verify(libroRepository).save(libro);
    }

    @Test
    @DisplayName("registrar() lanza IsbnDuplicadoException si el ISBN ya existe")
    void registrar_isbnDuplicado_lanzaExcepcion() {
        when(libroRepository.findByIsbn(anyString())).thenReturn(Optional.of(libro));

        assertThatThrownBy(() -> libroService.registrar(requestDTO))
                .isInstanceOf(IsbnDuplicadoException.class)
                .hasMessageContaining("978-0-13-235088-4");

        verify(libroRepository, never()).save(any());
    }

    // ── Consultar libros ───────────────────────────────────────────────────────

    @Test
    @DisplayName("consultarTodos() retorna lista de DTOs")
    void consultarTodos_retornaLista() {
        when(libroRepository.findAll()).thenReturn(List.of(libro));
        when(libroMapper.toResponse(libro)).thenReturn(responseDTO);

        List<LibroResponseDTO> resultado = libroService.consultarTodos();

        assertThat(resultado).hasSize(1);
    }

    @Test
    @DisplayName("consultarPorId() retorna DTO cuando el libro existe")
    void consultarPorId_libroExistente_retornaDTO() {
        when(libroRepository.findById(1L)).thenReturn(Optional.of(libro));
        when(libroMapper.toResponse(libro)).thenReturn(responseDTO);

        LibroResponseDTO resultado = libroService.consultarPorId(1L);

        assertThat(resultado.getId()).isEqualTo(1L);
    }

    @Test
    @DisplayName("consultarPorId() lanza RecursoNoEncontradoException cuando no existe")
    void consultarPorId_libroInexistente_lanzaExcepcion() {
        when(libroRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> libroService.consultarPorId(99L))
                .isInstanceOf(RecursoNoEncontradoException.class);
    }

    // ── Actualizar libros ──────────────────────────────────────────────────────

    @Test
    @DisplayName("actualizar() modifica los datos del libro y retorna DTO actualizado")
    void actualizar_libroExistente_retornaDTOActualizado() {
        LibroRequestDTO updateDTO = new LibroRequestDTO("Clean Code 2nd Ed", "Robert C. Martin", "978-0-13-235088-4", "Prentice Hall", 2020);
        LibroResponseDTO updatedResponse = new LibroResponseDTO(1L, "Clean Code 2nd Ed", "Robert C. Martin", "978-0-13-235088-4", "Prentice Hall", 2020, true);

        when(libroRepository.findById(1L)).thenReturn(Optional.of(libro));
        when(libroRepository.save(libro)).thenReturn(libro);
        when(libroMapper.toResponse(libro)).thenReturn(updatedResponse);

        LibroResponseDTO resultado = libroService.actualizar(1L, updateDTO);

        assertThat(resultado.getTitulo()).isEqualTo("Clean Code 2nd Ed");
    }

    // ── Eliminar libros ────────────────────────────────────────────────────────

    @Test
    @DisplayName("eliminar() borra el libro cuando no tiene préstamos activos")
    void eliminar_sinPrestamosActivos_borraLibro() {
        when(libroRepository.findById(1L)).thenReturn(Optional.of(libro));
        when(libroRepository.tienePrestamoActivo(1L)).thenReturn(false);

        libroService.eliminar(1L);

        verify(libroRepository).delete(libro);
    }

    @Test
    @DisplayName("eliminar() lanza PrestamoInvalidoException cuando tiene préstamos activos")
    void eliminar_conPrestamosActivos_lanzaExcepcion() {
        when(libroRepository.findById(1L)).thenReturn(Optional.of(libro));
        when(libroRepository.tienePrestamoActivo(1L)).thenReturn(true);

        assertThatThrownBy(() -> libroService.eliminar(1L))
                .isInstanceOf(PrestamoInvalidoException.class);

        verify(libroRepository, never()).delete(any());
    }
}
