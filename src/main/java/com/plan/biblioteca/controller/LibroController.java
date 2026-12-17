package com.plan.biblioteca.controller;

import com.plan.biblioteca.dto.LibroRequestDTO;
import com.plan.biblioteca.dto.LibroResponseDTO;
import com.plan.biblioteca.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de libros.
 * Expone DTOs únicamente y delega toda la lógica al servicio (ABSTRACCIÓN).
 */
@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @GetMapping
    public ResponseEntity<List<LibroResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(libroService.consultarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LibroResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.consultarPorId(id));
    }

    @PostMapping
    public ResponseEntity<LibroResponseDTO> registrar(@Valid @RequestBody LibroRequestDTO dto) {
        LibroResponseDTO creado = libroService.registrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LibroResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody LibroRequestDTO dto) {
        return ResponseEntity.ok(libroService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<LibroResponseDTO>> buscarPorTitulo(
            @RequestParam String titulo) {
        return ResponseEntity.ok(libroService.buscarPorTitulo(titulo));
    }

    @GetMapping("/buscar/autor")
    public ResponseEntity<List<LibroResponseDTO>> buscarPorAutor(
            @RequestParam String autor) {
        return ResponseEntity.ok(libroService.buscarPorAutor(autor));
    }

    @GetMapping("/{id}/disponibilidad")
    public ResponseEntity<LibroResponseDTO> consultarDisponibilidad(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.consultarDisponibilidad(id));
    }
}
