package com.plan.biblioteca.service;

import com.plan.biblioteca.dto.UsuarioRequestDTO;
import com.plan.biblioteca.dto.UsuarioResponseDTO;
import com.plan.biblioteca.exception.CorreoDuplicadoException;
import com.plan.biblioteca.exception.PrestamoInvalidoException;
import com.plan.biblioteca.exception.RecursoNoEncontradoException;
import com.plan.biblioteca.mapper.UsuarioMapper;
import com.plan.biblioteca.model.Usuario;
import com.plan.biblioteca.repository.UsuarioRepository;
import com.plan.biblioteca.service.impl.UsuarioServiceImpl;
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
@DisplayName("UsuarioService — pruebas unitarias")
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private UsuarioMapper usuarioMapper;

    @InjectMocks
    private UsuarioServiceImpl usuarioService;

    private UsuarioRequestDTO requestDTO;
    private Usuario usuario;
    private UsuarioResponseDTO responseDTO;

    @BeforeEach
    void setUp() {
        requestDTO = new UsuarioRequestDTO("Juan", "Pérez", "juan@example.com");
        usuario = new Usuario("Juan", "Pérez", "juan@example.com");
        usuario.setId(1L);
        responseDTO = new UsuarioResponseDTO(1L, "Juan", "Pérez", "juan@example.com", LocalDate.now());
    }

    // ── Registrar usuarios ─────────────────────────────────────────────────────

    @Test
    @DisplayName("registrar() guarda un usuario nuevo y retorna su DTO")
    void registrar_usuarioNuevo_retornaDTO() {
        when(usuarioRepository.existsByCorreo("juan@example.com")).thenReturn(false);
        when(usuarioMapper.toEntity(requestDTO)).thenReturn(usuario);
        when(usuarioRepository.save(usuario)).thenReturn(usuario);
        when(usuarioMapper.toResponse(usuario)).thenReturn(responseDTO);

        UsuarioResponseDTO resultado = usuarioService.registrar(requestDTO);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getCorreo()).isEqualTo("juan@example.com");
    }

    @Test
    @DisplayName("registrar() lanza CorreoDuplicadoException si el correo ya existe")
    void registrar_correoDuplicado_lanzaExcepcion() {
        when(usuarioRepository.existsByCorreo("juan@example.com")).thenReturn(true);

        assertThatThrownBy(() -> usuarioService.registrar(requestDTO))
                .isInstanceOf(CorreoDuplicadoException.class)
                .hasMessageContaining("juan@example.com");

        verify(usuarioRepository, never()).save(any());
    }

    // ── Consultar usuarios ─────────────────────────────────────────────────────

    @Test
    @DisplayName("consultarPorId() lanza RecursoNoEncontradoException cuando no existe")
    void consultarPorId_usuarioInexistente_lanzaExcepcion() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> usuarioService.consultarPorId(99L))
                .isInstanceOf(RecursoNoEncontradoException.class);
    }

    // ── Eliminar usuarios ──────────────────────────────────────────────────────

    @Test
    @DisplayName("eliminar() borra el usuario cuando no tiene préstamos activos")
    void eliminar_sinPrestamosActivos_borraUsuario() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(usuarioRepository.tienePrestamoActivo(1L)).thenReturn(false);

        usuarioService.eliminar(1L);

        verify(usuarioRepository).delete(usuario);
    }

    @Test
    @DisplayName("eliminar() lanza PrestamoInvalidoException cuando tiene préstamos activos")
    void eliminar_conPrestamosActivos_lanzaExcepcion() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(usuarioRepository.tienePrestamoActivo(1L)).thenReturn(true);

        assertThatThrownBy(() -> usuarioService.eliminar(1L))
                .isInstanceOf(PrestamoInvalidoException.class);

        verify(usuarioRepository, never()).delete(any());
    }
}
