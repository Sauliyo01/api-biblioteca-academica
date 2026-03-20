package com.biblioteca.bibliotecaApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.biblioteca.bibliotecaApi.model.Lector;

public interface LectorRepository extends JpaRepository<Lector, Long> {

}