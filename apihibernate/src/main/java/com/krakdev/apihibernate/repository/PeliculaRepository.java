package com.krakdev.apihibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.krakdev.apihibernate.entidades.Pelicula;

@Repository
public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {
    // Aquí no necesitas escribir nada más, JpaRepository ya tiene métodos como save, findAll, etc.
}