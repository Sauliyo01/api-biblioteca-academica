package com.biblioteca.bibliotecaApi.service;

import org.springframework.stereotype.Service;
import com.biblioteca.bibliotecaApi.model.Multa;
import com.biblioteca.bibliotecaApi.repository.MultaRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class MultaService {

    private final MultaRepository multaRepository;

    public MultaService(MultaRepository multaRepository) {
        this.multaRepository = multaRepository;
    }

    public Multa generarMulta(Multa multa) {

        multa.setFecha(LocalDate.now());

        return multaRepository.save(multa);
    }

    public List<Multa> obtenerMultasPorPrestamo(Long idPrestamo) {
        return multaRepository.findByIdPrestamo(idPrestamo);
    }
    
    // Agrégalo en MultaService.java
    public void pagarMulta(Long idMulta) {
        Multa multa = multaRepository.findById(idMulta).orElse(null);
        if (multa != null) {
            multa.setMonto(0f); // Al poner el monto en 0, el sistema sabrá que está pagada
            multaRepository.save(multa);
        }
    }
}