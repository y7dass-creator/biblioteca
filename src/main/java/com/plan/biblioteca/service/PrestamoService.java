package com.plan.biblioteca.service;

import com.plan.biblioteca.dto.PrestamoRequestDTO;
import com.plan.biblioteca.dto.PrestamoResponseDTO;

import java.util.List;

/**
 * Contrato de operaciones sobre préstamos (ABSTRACCIÓN mediante interfaz).
 */
public interface PrestamoService {

    PrestamoResponseDTO registrar(PrestamoRequestDTO dto);

    List<PrestamoResponseDTO> consultarTodos();

    PrestamoResponseDTO consultarPorId(Long id);

    List<PrestamoResponseDTO> consultarActivos();

    List<PrestamoResponseDTO> consultarPorUsuario(Long usuarioId);

    PrestamoResponseDTO registrarDevolucion(Long prestamoId);
}
