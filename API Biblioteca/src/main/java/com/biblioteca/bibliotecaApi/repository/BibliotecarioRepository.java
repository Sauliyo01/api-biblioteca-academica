package com.biblioteca.bibliotecaApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.biblioteca.bibliotecaApi.model.Bibliotecario;

public interface BibliotecarioRepository extends JpaRepository<Bibliotecario, Integer> {

    // 🔹 Método para login
    Optional<Bibliotecario> findByCorreoAndTelefono(String correo, String telefono);

}