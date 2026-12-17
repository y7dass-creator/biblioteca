package com.plan.biblioteca.repository;

import com.plan.biblioteca.model.EstadoPrestamo;
import com.plan.biblioteca.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {

    List<Prestamo> findByEstado(EstadoPrestamo estado);

    List<Prestamo> findByUsuarioId(Long usuarioId);

    Optional<Prestamo> findByLibroIdAndEstado(Long libroId, EstadoPrestamo estado);

    boolean existsByLibroIdAndEstado(Long libroId, EstadoPrestamo estado);
}
