package com.biblioteca.bibliotecaApi.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.biblioteca.bibliotecaApi.model.Bibliotecario;
import com.biblioteca.bibliotecaApi.repository.BibliotecarioRepository;

@Service
public class BibliotecarioService {

    private final BibliotecarioRepository repo;

    // 🔹 Inyección por constructor (recomendado)
    public BibliotecarioService(BibliotecarioRepository repo) {
        this.repo = repo;
    }

    // 🔹 LOGIN
    public Bibliotecario login(String correo, String telefono) {
        return repo.findByCorreoAndTelefono(correo, telefono)
                .orElse(null);
    }

    // 🔹 CRUD
    public List<Bibliotecario> obtenerTodos() {
        return repo.findAll();
    }

    public Bibliotecario guardar(Bibliotecario b) {
        return repo.save(b);
    }

    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}