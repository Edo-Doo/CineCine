package com.PrimerProyectoSB.Peliculas.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.PrimerProyectoSB.Peliculas.Models.Pelicula;

public interface PeliculasRepository extends JpaRepository<Pelicula, Long> {
}
