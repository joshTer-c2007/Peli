package com.krakdev.apihibernate.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.krakdev.apihibernate.entidades.Pelicula;
import com.krakdev.apihibernate.repository.PeliculaRepository;

@Service
public class PeliculaService {

    @Autowired
    private PeliculaRepository repo;

    public void guardar(Pelicula p) {
        repo.save(p);
    }

    public List<Pelicula> obtenerTodas() {
        return repo.findAll();
    }
}