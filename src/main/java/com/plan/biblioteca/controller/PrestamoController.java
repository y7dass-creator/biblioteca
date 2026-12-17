package com.plan.biblioteca.controller;

import com.plan.biblioteca.dto.PrestamoRequestDTO;
import com.plan.biblioteca.dto.PrestamoResponseDTO;
import com.plan.biblioteca.service.PrestamoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de préstamos.
 */
@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @GetMapping
    public ResponseEntity<List<PrestamoResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(prestamoService.consultarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrestamoResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(prestamoService.consultarPorId(id));
    }

    @GetMapping("/activos")
    public ResponseEntity<List<PrestamoResponseDTO>> obtenerActivos() {
        return ResponseEntity.ok(prestamoService.consultarActivos());
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<PrestamoResponseDTO>> obtenerPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(prestamoService.consultarPorUsuario(usuarioId));
    }

    @PostMapping
    public ResponseEntity<PrestamoResponseDTO> registrar(@Valid @RequestBody PrestamoRequestDTO dto) {
        PrestamoResponseDTO creado = prestamoService.registrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}/devolucion")
    public ResponseEntity<PrestamoResponseDTO> registrarDevolucion(@PathVariable Long id) {
        return ResponseEntity.ok(prestamoService.registrarDevolucion(id));
    }
}
