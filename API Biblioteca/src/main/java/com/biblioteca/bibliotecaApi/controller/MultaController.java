package com.biblioteca.bibliotecaApi.controller;

import org.springframework.web.bind.annotation.*;
import com.biblioteca.bibliotecaApi.model.Multa;
import com.biblioteca.bibliotecaApi.service.MultaService;

import java.util.List;

@RestController
@RequestMapping("/multas")
@CrossOrigin(origins = "http://localhost:3000")
public class MultaController {

    private final MultaService multaService;

    public MultaController(MultaService multaService) {
        this.multaService = multaService;
    }

    @PostMapping
    public Multa generarMulta(@RequestBody Multa multa) {
        return multaService.generarMulta(multa);
    }

    @GetMapping("/{idPrestamo}")
    public List<Multa> obtenerPorPrestamo(@PathVariable Long idPrestamo) {
        return multaService.obtenerMultasPorPrestamo(idPrestamo);
    }

    // Agrégalo en MultaController.java
    @PutMapping("/{idMulta}/pagar")
    public void pagarMulta(@PathVariable Long idMulta) {
        multaService.pagarMulta(idMulta);
    }
}