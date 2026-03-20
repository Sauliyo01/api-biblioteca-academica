package com.biblioteca.bibliotecaApi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.biblioteca.bibliotecaApi.model.Lector;
import com.biblioteca.bibliotecaApi.service.LectorService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/lectores")
public class LectorController {

    private final LectorService lectorService;

    public LectorController(LectorService lectorService){
        this.lectorService = lectorService;
    }

    @GetMapping
    public List<Lector> obtenerLectores(){
        return lectorService.obtenerLectores();
    }

    @GetMapping("/{id}")
    public Lector obtenerPorId(@PathVariable Long id){
        return lectorService.obtenerPorId(id);
    }

    @PostMapping
    public Lector crearLector(@RequestBody Lector lector){
        return lectorService.guardar(lector);
    }

    @PutMapping("/{id}")
    public Lector actualizarLector(@PathVariable Long id, @RequestBody Lector lector){
        lector.setIdLector(id);
        return lectorService.guardar(lector);
    }

    @DeleteMapping("/{id}")
    public void eliminarLector(@PathVariable Long id){
        lectorService.eliminar(id);
    }
}