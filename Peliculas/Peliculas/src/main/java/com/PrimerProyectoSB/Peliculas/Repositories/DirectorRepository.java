package com.PrimerProyectoSB.Peliculas.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.PrimerProyectoSB.Peliculas.Models.Director;

public interface DirectorRepository extends JpaRepository<Director, Long> {
}
