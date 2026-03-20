package com.biblioteca.bibliotecaApi.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

import com.biblioteca.bibliotecaApi.model.Libro;
import com.biblioteca.bibliotecaApi.service.LibroService;
import org.springframework.http.ResponseEntity;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/libros")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService){
        this.libroService = libroService;
    }

    @GetMapping
    public List<Libro> obtenerLibros(){
        return libroService.obtenerTodos();
    }

    @GetMapping("/{isbn}")
    public ResponseEntity<?> obtenerLibro(@PathVariable String isbn) {

        Optional<Libro> libro = libroService.obtenerPorId(isbn);

        if (libro.isPresent()) {
            return ResponseEntity.ok(libro.get());
        } else {
            return ResponseEntity.status(404).body("Libro no encontrado");
        }
    }

    @PostMapping
    public Libro crearLibro(@RequestBody Libro libro){
        return libroService.guardar(libro);
    }

    @PutMapping("/{isbn}")
    public Libro actualizar(@PathVariable String isbn, @RequestBody Libro libro){
        return libroService.actualizar(isbn, libro);
    }

    @DeleteMapping("/{isbn}")
    public String eliminarLibro(@PathVariable String isbn){
        libroService.eliminar(isbn);
        return "Libro eliminado";
    }
}