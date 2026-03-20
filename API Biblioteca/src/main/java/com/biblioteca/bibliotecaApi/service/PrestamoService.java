package com.biblioteca.bibliotecaApi.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

import com.biblioteca.bibliotecaApi.model.Libro;
import com.biblioteca.bibliotecaApi.model.Lector;
import com.biblioteca.bibliotecaApi.model.Prestamo;
import com.biblioteca.bibliotecaApi.repository.PrestamoRepository;

@Service
public class PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final LibroService libroService;
    private final LectorService lectorService; // Necesario para saber si es profesor o alumno

    public PrestamoService(PrestamoRepository prestamoRepository, LibroService libroService,
            LectorService lectorService) {
        this.prestamoRepository = prestamoRepository;
        this.libroService = libroService;
        this.lectorService = lectorService;
    }

    public Prestamo registrarPrestamo(Prestamo prestamo) {
        // 1. Reducir stock del libro
        libroService.reducirStock(prestamo.getIsbnLibro());

        // 2. Obtener los datos del lector para saber si es profesor
        Lector lector = lectorService.obtenerPorId(prestamo.getIdLector());

        // 3. Configurar fechas automáticamente
        LocalDate fechaActual = LocalDate.now();
        prestamo.setFechaPrestamo(fechaActual);

        if (lector != null && lector.isProfesor()) {
            prestamo.setFechaDevolucion(fechaActual.plusDays(15)); // 15 días para profesores
        } else {
            prestamo.setFechaDevolucion(fechaActual.plusDays(7)); // 7 días para alumnos
        }

        // 4. Configurar estado inicial
        prestamo.setEstado("activo");

        return prestamoRepository.save(prestamo);
    }

    public List<Prestamo> obtenerPrestamos() {
        return prestamoRepository.findAll();
    }

    // ✅ ESTE ES EL MÉTODO QUE LE FALTABA A TU CONTROLLER
    public List<Prestamo> obtenerPrestamosActivos() {
        return prestamoRepository.findByEstado("activo");
    }

    // ✅ MÉTODO DE DEVOLUCIÓN QUE YA TENÍAS
    public void devolverLibro(Long idPrestamo) {
        Prestamo prestamo = prestamoRepository.findById(idPrestamo).orElse(null);

        if (prestamo != null) {
            // 1. Cambiamos el estado para que desaparezca de la tabla de activos en React
            prestamo.setEstado("devuelto");
            prestamoRepository.save(prestamo);

            // 2. Restauramos el stock del libro
            Libro libro = libroService.obtenerPorId(prestamo.getIsbnLibro()).orElse(null);
            if (libro != null) {
                libro.setStock(libro.getStock() + 1);
                libro.setDisponible(true); // Por si estaba en false al llegar a 0
                libroService.guardar(libro);
            }
        }
    }
}