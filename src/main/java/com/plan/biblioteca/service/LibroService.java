package com.plan.biblioteca.service;

import com.plan.biblioteca.dto.LibroRequestDTO;
import com.plan.biblioteca.dto.LibroResponseDTO;

import java.util.List;

/**
 * Contrato de operaciones sobre libros (ABSTRACCIÓN mediante interfaz).
 * Permite diferentes implementaciones sin acoplar la capa de controladores.
 */
public interface LibroService {

    LibroResponseDTO registrar(LibroRequestDTO dto);

    List<LibroResponseDTO> consultarTodos();

    LibroResponseDTO consultarPorId(Long id);

    LibroResponseDTO actualizar(Long id, LibroRequestDTO dto);

    void eliminar(Long id);

    List<LibroResponseDTO> buscarPorTitulo(String titulo);

    List<LibroResponseDTO> buscarPorAutor(String autor);

    LibroResponseDTO consultarDisponibilidad(Long id);
}
