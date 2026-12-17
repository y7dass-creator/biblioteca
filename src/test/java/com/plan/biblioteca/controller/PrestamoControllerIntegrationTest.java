package com.plan.biblioteca.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.plan.biblioteca.dto.PrestamoRequestDTO;
import com.plan.biblioteca.dto.PrestamoResponseDTO;
import com.plan.biblioteca.exception.LibroNoDisponibleException;
import com.plan.biblioteca.service.PrestamoService;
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
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PrestamoController.class)
@DisplayName("PrestamoController — pruebas de integración MockMvc")
class PrestamoControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PrestamoService prestamoService;

    @Autowired
    private ObjectMapper objectMapper;

    private PrestamoResponseDTO prestamoActivo() {
        return new PrestamoResponseDTO(1L, 1L, "Clean Code", 1L, "Juan Pérez",
                LocalDate.now(), LocalDate.now().plusDays(14), null, "ACTIVO");
    }

    @Test
    @DisplayName("GET /api/prestamos retorna 200 con la lista de préstamos")
    void obtenerTodos_retorna200() throws Exception {
        when(prestamoService.consultarTodos()).thenReturn(List.of(prestamoActivo()));

        mockMvc.perform(get("/api/prestamos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].estado").value("ACTIVO"));
    }

    @Test
    @DisplayName("GET /api/prestamos/activos retorna 200 con préstamos activos")
    void obtenerActivos_retorna200() throws Exception {
        when(prestamoService.consultarActivos()).thenReturn(List.of(prestamoActivo()));

        mockMvc.perform(get("/api/prestamos/activos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].libroTitulo").value("Clean Code"));
    }

    @Test
    @DisplayName("POST /api/prestamos retorna 201 con el préstamo creado")
    void registrar_valido_retorna201() throws Exception {
        PrestamoRequestDTO req = new PrestamoRequestDTO(1L, 1L, LocalDate.now().plusDays(14));
        when(prestamoService.registrar(any())).thenReturn(prestamoActivo());

        mockMvc.perform(post("/api/prestamos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.estado").value("ACTIVO"));
    }

    @Test
    @DisplayName("POST /api/prestamos retorna 409 cuando el libro no está disponible")
    void registrar_libroNoDisponible_retorna409() throws Exception {
        PrestamoRequestDTO req = new PrestamoRequestDTO(1L, 1L, LocalDate.now().plusDays(14));
        when(prestamoService.registrar(any())).thenThrow(new LibroNoDisponibleException(1L));

        mockMvc.perform(post("/api/prestamos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("PUT /api/prestamos/{id}/devolucion retorna 200 con préstamo devuelto")
    void registrarDevolucion_valido_retorna200() throws Exception {
        PrestamoResponseDTO devuelto = new PrestamoResponseDTO(1L, 1L, "Clean Code", 1L, "Juan Pérez",
                LocalDate.now(), LocalDate.now().plusDays(14), LocalDate.now(), "DEVUELTO");
        when(prestamoService.registrarDevolucion(eq(1L))).thenReturn(devuelto);

        mockMvc.perform(put("/api/prestamos/1/devolucion"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("DEVUELTO"));
    }
}
