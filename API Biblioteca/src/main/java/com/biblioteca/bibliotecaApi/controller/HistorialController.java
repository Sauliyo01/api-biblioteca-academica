package com.biblioteca.bibliotecaApi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.biblioteca.bibliotecaApi.model.Historial;
import com.biblioteca.bibliotecaApi.service.HistorialService;

@RestController
@RequestMapping("/historial")
public class HistorialController {

    private final HistorialService service;

    public HistorialController(HistorialService service) {
        this.service = service;
    }

    @GetMapping
    public List<Historial> obtenerTodos() {
        return service.obtenerTodos();
    }

    @PostMapping
    public Historial guardar(@RequestBody Historial h) {
        return service.guardar(h);
    }
}