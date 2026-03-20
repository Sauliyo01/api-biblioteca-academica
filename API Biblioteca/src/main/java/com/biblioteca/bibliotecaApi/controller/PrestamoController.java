package com.biblioteca.bibliotecaApi.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.biblioteca.bibliotecaApi.model.Prestamo;
import com.biblioteca.bibliotecaApi.model.PrestamoDTO;
import com.biblioteca.bibliotecaApi.model.DetalleHistorialDTO;
import com.biblioteca.bibliotecaApi.model.Multa;
import com.biblioteca.bibliotecaApi.model.Libro;
import com.biblioteca.bibliotecaApi.model.Lector;
import com.biblioteca.bibliotecaApi.service.PrestamoService;
import com.biblioteca.bibliotecaApi.service.LibroService;
import com.biblioteca.bibliotecaApi.service.LectorService;
import com.biblioteca.bibliotecaApi.service.MultaService;
import com.biblioteca.bibliotecaApi.repository.PrestamoRepository;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;
    private final LibroService libroService;
    private final LectorService lectorService;
    private final MultaService multaService;
    private final PrestamoRepository prestamoRepository;

    // Inyectamos los 5 servicios/repositorios necesarios para armar ambas vistas
    public PrestamoController(PrestamoService prestamoService, LibroService libroService,
            LectorService lectorService, MultaService multaService,
            PrestamoRepository prestamoRepository) {
        this.prestamoService = prestamoService;
        this.libroService = libroService;
        this.lectorService = lectorService;
        this.multaService = multaService;
        this.prestamoRepository = prestamoRepository;
    }

    @GetMapping
    public List<Prestamo> obtenerPrestamos() {
        return prestamoService.obtenerPrestamos();
    }

    @PostMapping
    public Prestamo registrarPrestamo(@RequestBody Prestamo prestamo) {
        return prestamoService.registrarPrestamo(prestamo);
    }

    // ENDPOINT: Obtener solo los préstamos activos formateados para React
    @GetMapping("/activos")
    public List<PrestamoDTO> obtenerPrestamosActivosDTO() {
        List<Prestamo> prestamosActivos = prestamoService.obtenerPrestamosActivos();
        List<PrestamoDTO> prestamosDTO = new ArrayList<>();

        for (Prestamo p : prestamosActivos) {
            String titulo = "Libro no encontrado";
            String nombre = "Lector no encontrado";

            // Buscamos el libro
            Libro libro = libroService.obtenerPorId(p.getIsbnLibro()).orElse(null);
            if (libro != null)
                titulo = libro.getTitulo();

            // Buscamos al lector
            Lector lector = lectorService.obtenerPorId(p.getIdLector());
            if (lector != null)
                nombre = lector.getNombre();

            // Armamos el paquete DTO
            prestamosDTO.add(new PrestamoDTO(
                    p.getIdPrestamo(),
                    titulo,
                    nombre,
                    p.getFechaPrestamo(),
                    p.getFechaDevolucion()));
        }
        return prestamosDTO;
    }

    // ENDPOINT: Para el botón de "Devolver" en React
    @PutMapping("/{id}/devolver")
    public void devolverLibro(@PathVariable Long id) {
        prestamoService.devolverLibro(id);
    }

    // NUEVO ENDPOINT: Historial del Lector
    @GetMapping("/lector/{idLector}/historial")
    public List<DetalleHistorialDTO> obtenerHistorialLector(@PathVariable Long idLector) {
        // 1. Buscamos todos los préstamos de este lector
        List<Prestamo> prestamos = prestamoRepository.findByIdLector(idLector);
        List<DetalleHistorialDTO> historialDTO = new ArrayList<>();

        for (Prestamo p : prestamos) {
            String titulo = "Libro no encontrado";
            Libro libro = libroService.obtenerPorId(p.getIsbnLibro()).orElse(null);
            if (libro != null)
                titulo = libro.getTitulo();

            // 2. Buscamos la lista de multas de este préstamo
            List<Multa> multas = multaService.obtenerMultasPorPrestamo(p.getIdPrestamo());

            // 3. Empaquetamos todo mandando la lista DIRECTA (Sin sumar montos)
            historialDTO.add(new DetalleHistorialDTO(
                    p.getIdPrestamo(),
                    titulo,
                    p.getFechaPrestamo(),
                    p.getFechaDevolucion(),
                    p.getEstado(),
                    multas));
        }
        return historialDTO;
    }
}