package com.biblioteca.bibliotecaApi.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

import com.biblioteca.bibliotecaApi.model.Libro;
import com.biblioteca.bibliotecaApi.repository.LibroRepository;

@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository){
        this.libroRepository = libroRepository;
    }

    public List<Libro> obtenerTodos(){
        return libroRepository.findAll();
    }

    public Optional<Libro> obtenerPorId(String isbn){
        return libroRepository.findById(isbn);
    }

    public Libro guardar(Libro libro){
        return libroRepository.save(libro);
    }

    public Libro actualizar(String isbn, Libro libro){

        Libro libroExistente = libroRepository.findById(isbn).orElse(null);

        if(libroExistente != null){

            libroExistente.setTitulo(libro.getTitulo());
            libroExistente.setAutor(libro.getAutor());
            libroExistente.setEditorial(libro.getEditorial());
            libroExistente.setStock(libro.getStock());
            libroExistente.setDisponible(libro.isDisponible());

            return libroRepository.save(libroExistente);
        }

        return null;
    }

    public void eliminar(String isbn){
        libroRepository.deleteById(isbn);
    }

    public void reducirStock(String isbn){

        Libro libro = libroRepository.findById(isbn).orElse(null);

        if(libro != null && libro.getStock() > 0){

            libro.setStock(libro.getStock() - 1);

            if(libro.getStock() == 0){
                libro.setDisponible(false);
            }

            libroRepository.save(libro);
        }
    }
}