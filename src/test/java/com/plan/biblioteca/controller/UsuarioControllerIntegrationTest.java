package com.plan.biblioteca.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.plan.biblioteca.dto.UsuarioRequestDTO;
import com.plan.biblioteca.dto.UsuarioResponseDTO;
import com.plan.biblioteca.exception.CorreoDuplicadoException;
import com.plan.biblioteca.service.UsuarioService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UsuarioController.class)
@DisplayName("UsuarioController — pruebas de integración MockMvc")
class UsuarioControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UsuarioService usuarioService;

    @Autowired
    private ObjectMapper objectMapper;

    private UsuarioResponseDTO usuarioResponse() {
        return new UsuarioResponseDTO(1L, "Juan", "Pérez", "juan@example.com", LocalDate.now());
    }

    @Test
    @DisplayName("GET /api/usuarios retorna 200 con la lista de usuarios")
    void obtenerTodos_retorna200() throws Exception {
        when(usuarioService.consultarTodos()).thenReturn(List.of(usuarioResponse()));

        mockMvc.perform(get("/api/usuarios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].correo").value("juan@example.com"));
    }

    @Test
    @DisplayName("POST /api/usuarios retorna 201 con el usuario creado")
    void registrar_valido_retorna201() throws Exception {
        UsuarioRequestDTO req = new UsuarioRequestDTO("Juan", "Pérez", "juan@example.com");
        when(usuarioService.registrar(any())).thenReturn(usuarioResponse());

        mockMvc.perform(post("/api/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value("Juan"));
    }

    @Test
    @DisplayName("POST /api/usuarios retorna 400 con correo inválido")
    void registrar_correoInvalido_retorna400() throws Exception {
        UsuarioRequestDTO req = new UsuarioRequestDTO("Juan", "Pérez", "no-es-un-correo");

        mockMvc.perform(post("/api/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/usuarios retorna 409 con correo duplicado")
    void registrar_correoDuplicado_retorna409() throws Exception {
        UsuarioRequestDTO req = new UsuarioRequestDTO("Juan", "Pérez", "juan@example.com");
        when(usuarioService.registrar(any())).thenThrow(new CorreoDuplicadoException("juan@example.com"));

        mockMvc.perform(post("/api/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isConflict());
    }
}
