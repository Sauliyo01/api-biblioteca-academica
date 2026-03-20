package com.biblioteca.bibliotecaApi.model;

import java.time.LocalDate;

// Esta clase solo sirve para empaquetar los datos bonitos para React
public class PrestamoDTO {

    private Long idPrestamo;
    private String tituloLibro;
    private String nombreLector;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private boolean estaAtrasado; // Para poner tu etiqueta roja o verde

    // Constructor vacío
    public PrestamoDTO() {
    }

    // Constructor con datos
    public PrestamoDTO(Long idPrestamo, String tituloLibro, String nombreLector, LocalDate fechaPrestamo,
            LocalDate fechaDevolucion) {
        this.idPrestamo = idPrestamo;
        this.tituloLibro = tituloLibro;
        this.nombreLector = nombreLector;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;

        // Lógica de oro: Si la fecha de hoy es mayor a la de devolución, está atrasado
        this.estaAtrasado = fechaDevolucion != null && LocalDate.now().isAfter(fechaDevolucion);
    }

    // Getters y Setters
    public Long getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(Long idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public String getTituloLibro() {
        return tituloLibro;
    }

    public void setTituloLibro(String tituloLibro) {
        this.tituloLibro = tituloLibro;
    }

    public String getNombreLector() {
        return nombreLector;
    }

    public void setNombreLector(String nombreLector) {
        this.nombreLector = nombreLector;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public boolean isEstaAtrasado() {
        return estaAtrasado;
    }

    public void setEstaAtrasado(boolean estaAtrasado) {
        this.estaAtrasado = estaAtrasado;
    }
}