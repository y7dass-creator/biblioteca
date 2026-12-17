package com.plan.biblioteca.service.impl;

import com.plan.biblioteca.dto.UsuarioRequestDTO;
import com.plan.biblioteca.dto.UsuarioResponseDTO;
import com.plan.biblioteca.exception.CorreoDuplicadoException;
import com.plan.biblioteca.exception.PrestamoInvalidoException;
import com.plan.biblioteca.exception.RecursoNoEncontradoException;
import com.plan.biblioteca.mapper.UsuarioMapper;
import com.plan.biblioteca.model.Usuario;
import com.plan.biblioteca.repository.UsuarioRepository;
import com.plan.biblioteca.service.UsuarioService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación concreta de {@link UsuarioService}.
 */
@Service
@Transactional
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
    }

    @Override
    public UsuarioResponseDTO registrar(UsuarioRequestDTO dto) {
        if (usuarioRepository.existsByCorreo(dto.getCorreo())) {
            throw new CorreoDuplicadoException(dto.getCorreo());
        }
        Usuario usuario = usuarioMapper.toEntity(dto);
        Usuario guardado = usuarioRepository.save(usuario);
        return usuarioMapper.toResponse(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> consultarTodos() {
        return usuarioRepository.findAll()
                .stream()
                .map(usuarioMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioResponseDTO consultarPorId(Long id) {
        return usuarioMapper.toResponse(obtenerUsuarioPorId(id));
    }

    @Override
    public UsuarioResponseDTO actualizar(Long id, UsuarioRequestDTO dto) {
        Usuario usuario = obtenerUsuarioPorId(id);

        // Si el correo cambia, verificar unicidad
        if (!usuario.getCorreo().equals(dto.getCorreo())) {
            usuarioRepository.findByCorreo(dto.getCorreo()).ifPresent(existente -> {
                if (!existente.getId().equals(id)) {
                    throw new CorreoDuplicadoException(dto.getCorreo());
                }
            });
        }

        usuarioMapper.actualizarDesdeDTO(dto, usuario);
        return usuarioMapper.toResponse(usuarioRepository.save(usuario));
    }

    @Override
    public void eliminar(Long id) {
        Usuario usuario = obtenerUsuarioPorId(id);
        if (usuarioRepository.tienePrestamoActivo(id)) {
            throw new PrestamoInvalidoException(
                    "No se puede eliminar al usuario '" + usuario.getNombre()
                            + " " + usuario.getApellido() + "' porque tiene préstamos activos");
        }
        usuarioRepository.delete(usuario);
    }

    // ── Método privado de soporte ──────────────────────────────────────────────

    private Usuario obtenerUsuarioPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario", id));
    }
}
