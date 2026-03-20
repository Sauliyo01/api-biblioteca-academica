package com.biblioteca.bibliotecaApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.biblioteca.bibliotecaApi.model.Historial;

public interface HistorialRepository extends JpaRepository<Historial, Integer> {
}