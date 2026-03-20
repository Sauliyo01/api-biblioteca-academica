package com.biblioteca.bibliotecaApi.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.biblioteca.bibliotecaApi.model.Bibliotecario;
import com.biblioteca.bibliotecaApi.service.BibliotecarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/bibliotecarios")
@CrossOrigin
public class BibliotecarioController {

    private final BibliotecarioService service;

    public BibliotecarioController(BibliotecarioService service) {
        this.service = service;
    }

@PostMapping("/login")
public ResponseEntity<?> login(@RequestBody Bibliotecario b) {

    Bibliotecario user = service.login(b.getCorreo(), b.getTelefono());

    if (user != null) {
        return ResponseEntity.ok(user); // ✅ 200 OK
    } else {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Credenciales incorrectas"); // ❌ 401
    }
}

    // 🔹 CRUD
    @GetMapping
    public List<Bibliotecario> listar() {
        return service.obtenerTodos();
    }

    @PostMapping
    public Bibliotecario crear(@RequestBody Bibliotecario b) {
        return service.guardar(b);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return "Bibliotecario eliminado correctamente";
    }
}