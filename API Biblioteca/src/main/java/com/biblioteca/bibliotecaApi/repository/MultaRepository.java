package com.biblioteca.bibliotecaApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.biblioteca.bibliotecaApi.model.Multa;
import java.util.List;

public interface MultaRepository extends JpaRepository<Multa, Long> {
    List<Multa> findByIdPrestamo(Long idPrestamo);
}