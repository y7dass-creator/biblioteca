package com.plan.biblioteca.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.plan.biblioteca.dto.LibroRequestDTO;
import com.plan.biblioteca.dto.LibroResponseDTO;
import com.plan.biblioteca.exception.IsbnDuplicadoException;
import com.plan.biblioteca.exception.RecursoNoEncontradoException;
import com.plan.biblioteca.service.LibroService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LibroController.class)
@DisplayName("LibroController — pruebas de integración MockMvc")
class LibroControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LibroService libroService;

    @Autowired
    private ObjectMapper objectMapper;

    private LibroResponseDTO libroResponse() {
        return new LibroResponseDTO(1L, "Clean Code", "Robert C. Martin",
                "978-0-13-235088-4", "Prentice Hall", 2008, true);
    }

    @Test
    @DisplayName("GET /api/libros retorna 200 con la lista de libros")
    void obtenerTodos_retorna200() throws Exception {
        when(libroService.consultarTodos()).thenReturn(List.of(libroResponse()));

        mockMvc.perform(get("/api/libros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].titulo").value("Clean Code"));
    }

    @Test
    @DisplayName("GET /api/libros/{id} retorna 200 cuando el libro existe")
    void obtenerPorId_existente_retorna200() throws Exception {
        when(libroService.consultarPorId(1L)).thenReturn(libroResponse());

        mockMvc.perform(get("/api/libros/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isbn").value("978-0-13-235088-4"));
    }

    @Test
    @DisplayName("GET /api/libros/{id} retorna 404 cuando el libro no existe")
    void obtenerPorId_inexistente_retorna404() throws Exception {
        when(libroService.consultarPorId(99L)).thenThrow(new RecursoNoEncontradoException("Libro", 99L));

        mockMvc.perform(get("/api/libros/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("POST /api/libros retorna 201 con el libro creado")
    void registrar_valido_retorna201() throws Exception {
        LibroRequestDTO req = new LibroRequestDTO("Clean Code", "Robert C. Martin",
                "978-0-13-235088-4", "Prentice Hall", 2008);
        when(libroService.registrar(any())).thenReturn(libroResponse());

        mockMvc.perform(post("/api/libros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    @DisplayName("POST /api/libros retorna 400 cuando el título está vacío")
    void registrar_sinTitulo_retorna400() throws Exception {
        LibroRequestDTO req = new LibroRequestDTO("", "Robert C. Martin",
                "978-0-13-235088-4", "Prentice Hall", 2008);

        mockMvc.perform(post("/api/libros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/libros retorna 409 cuando el ISBN está duplicado")
    void registrar_isbnDuplicado_retorna409() throws Exception {
        LibroRequestDTO req = new LibroRequestDTO("Clean Code", "Robert C. Martin",
                "978-0-13-235088-4", "Prentice Hall", 2008);
        when(libroService.registrar(any())).thenThrow(new IsbnDuplicadoException("978-0-13-235088-4"));

        mockMvc.perform(post("/api/libros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("PUT /api/libros/{id} retorna 200 con libro actualizado")
    void actualizar_valido_retorna200() throws Exception {
        LibroRequestDTO req = new LibroRequestDTO("Clean Code Ed2", "Robert C. Martin",
                "978-0-13-235088-4", "Prentice Hall", 2020);
        when(libroService.actualizar(eq(1L), any())).thenReturn(libroResponse());

        mockMvc.perform(put("/api/libros/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("DELETE /api/libros/{id} retorna 204 al eliminar")
    void eliminar_existente_retorna204() throws Exception {
        doNothing().when(libroService).eliminar(1L);

        mockMvc.perform(delete("/api/libros/1"))
                .andExpect(status().isNoContent());
    }
}
