package com.biblioteca.bibliotecaApi.model;

import java.time.LocalDate;
import java.util.List; // Importante

public class DetalleHistorialDTO {

    private Long idPrestamo;
    private String tituloLibro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private String estado;
    private boolean estaAtrasado;
    private List<Multa> multas; // 🌟 CAMBIADO: Ahora enviamos la lista completa

    public DetalleHistorialDTO() {
    }

    public DetalleHistorialDTO(Long idPrestamo, String tituloLibro, LocalDate fechaPrestamo,
            LocalDate fechaDevolucion, String estado, List<Multa> multas) {
        this.idPrestamo = idPrestamo;
        this.tituloLibro = tituloLibro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.estado = estado;
        this.multas = multas;

        this.estaAtrasado = "activo".equals(estado) && fechaDevolucion != null
                && LocalDate.now().isAfter(fechaDevolucion);
    }

    // Getters y Setters actualizados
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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean isEstaAtrasado() {
        return estaAtrasado;
    }

    public void setEstaAtrasado(boolean estaAtrasado) {
        this.estaAtrasado = estaAtrasado;
    }

    public List<Multa> getMultas() {
        return multas;
    }

    public void setMultas(List<Multa> multas) {
        this.multas = multas;
    }
}