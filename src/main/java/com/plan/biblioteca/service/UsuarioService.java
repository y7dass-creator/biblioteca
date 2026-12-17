package com.plan.biblioteca.service;

import com.plan.biblioteca.dto.UsuarioRequestDTO;
import com.plan.biblioteca.dto.UsuarioResponseDTO;

import java.util.List;

/**
 * Contrato de operaciones sobre usuarios (ABSTRACCIÓN mediante interfaz).
 */
public interface UsuarioService {

    UsuarioResponseDTO registrar(UsuarioRequestDTO dto);

    List<UsuarioResponseDTO> consultarTodos();

    UsuarioResponseDTO consultarPorId(Long id);

    UsuarioResponseDTO actualizar(Long id, UsuarioRequestDTO dto);

    void eliminar(Long id);
}
