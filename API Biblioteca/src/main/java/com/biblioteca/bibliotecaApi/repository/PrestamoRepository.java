package com.biblioteca.bibliotecaApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.biblioteca.bibliotecaApi.model.Prestamo;
import java.util.List;

public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {

    // ✅ Esta es la línea mágica que le faltaba a tu repositorio
    List<Prestamo> findByEstado(String estado);

    List<Prestamo> findByIdLector(Long idLector);
}