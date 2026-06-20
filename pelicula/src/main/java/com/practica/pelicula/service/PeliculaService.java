package com.practica.pelicula.service;

import com.practica.pelicula.model.Pelicula;
import com.practica.pelicula.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PeliculaService {

    @Autowired
    private PeliculaRepository peliculaRepository;

    public Pelicula crear(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    public List<Pelicula> obtenerTodas() {
        return peliculaRepository.findAll();
    }

    public Optional<Pelicula> obtenerPorId(Long id) {
        return peliculaRepository.findById(id);
    }

    public Optional<Pelicula> actualizar(Long id, Pelicula nueva) {
        return peliculaRepository.findById(id).map(existente -> {
            existente.setTitulo(nueva.getTitulo());
            existente.setDirector(nueva.getDirector());
            existente.setAnioLanzamiento(nueva.getAnioLanzamiento());
            existente.setGenero(nueva.getGenero());
            existente.setSinopsis(nueva.getSinopsis());
            return peliculaRepository.save(existente);
        });
    }

    public boolean eliminar(Long id) {
        if (peliculaRepository.existsById(id)) {
            peliculaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}