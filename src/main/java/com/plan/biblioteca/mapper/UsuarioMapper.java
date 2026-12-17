package com.plan.biblioteca.mapper;

import com.plan.biblioteca.dto.UsuarioRequestDTO;
import com.plan.biblioteca.dto.UsuarioResponseDTO;
import com.plan.biblioteca.model.Usuario;
import org.springframework.stereotype.Component;

/**
 * Convierte entre la entidad {@link Usuario} y sus DTOs.
 */
@Component
public class UsuarioMapper {

    public Usuario toEntity(UsuarioRequestDTO dto) {
        return new Usuario(dto.getNombre(), dto.getApellido(), dto.getCorreo());
    }

    public UsuarioResponseDTO toResponse(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getCorreo(),
                usuario.getFechaRegistro()
        );
    }

    public void actualizarDesdeDTO(UsuarioRequestDTO dto, Usuario usuario) {
        usuario.setNombre(dto.getNombre());
        usuario.setApellido(dto.getApellido());
        usuario.setCorreo(dto.getCorreo());
    }
}
