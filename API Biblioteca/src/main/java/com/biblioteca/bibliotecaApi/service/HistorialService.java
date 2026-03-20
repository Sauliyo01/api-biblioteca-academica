package com.biblioteca.bibliotecaApi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.biblioteca.bibliotecaApi.model.Historial;
import com.biblioteca.bibliotecaApi.repository.HistorialRepository;

@Service
public class HistorialService {

    private final HistorialRepository repository;

    public HistorialService(HistorialRepository repository) {
        this.repository = repository;
    }

    public List<Historial> obtenerTodos() {
        return repository.findAll();
    }

    public Historial guardar(Historial h) {
        return repository.save(h);
    }
}