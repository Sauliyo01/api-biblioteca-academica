package com.biblioteca.bibliotecaApi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.biblioteca.bibliotecaApi.model.Lector;
import com.biblioteca.bibliotecaApi.repository.LectorRepository;

@Service
public class LectorService {

    private final LectorRepository lectorRepository;

    public LectorService(LectorRepository lectorRepository){
        this.lectorRepository = lectorRepository;
    }

    public List<Lector> obtenerLectores(){
        return lectorRepository.findAll();
    }

    public Lector obtenerPorId(Long id){
        return lectorRepository.findById(id).orElse(null);
    }

    public Lector guardar(Lector lector){
        return lectorRepository.save(lector);
    }

    public void eliminar(Long id){
        lectorRepository.deleteById(id);
    }
}