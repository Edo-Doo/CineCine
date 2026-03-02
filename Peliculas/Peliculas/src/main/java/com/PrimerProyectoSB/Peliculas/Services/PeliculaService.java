package com.PrimerProyectoSB.Peliculas.Services;

import com.PrimerProyectoSB.Peliculas.Models.Director;
import com.PrimerProyectoSB.Peliculas.Models.Pelicula;
import com.PrimerProyectoSB.Peliculas.Repositories.DirectorRepository;
import com.PrimerProyectoSB.Peliculas.Repositories.PeliculasRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PeliculaService {

    private final PeliculasRepository peliculaRepository;
    private final DirectorRepository directorRepository;

    public PeliculaService(PeliculasRepository peliculaRepository,
                           DirectorRepository directorRepository) {
        this.peliculaRepository = peliculaRepository;
        this.directorRepository = directorRepository;
    }

    public List<Pelicula> obtenerTodas() {
        return peliculaRepository.findAll();
    }

    public Optional<Pelicula> obtenerPorId(Long id) {
        return peliculaRepository.findById(id);
    }

    public Pelicula guardar(Pelicula pelicula) {
        Long directorId = pelicula.getDirector().getId();

        //Validacion en caso de no existir el director
        Director director = directorRepository.findById(directorId)
                .orElseThrow(() -> new RuntimeException("Director no encontrado"));

        pelicula.setDirector(director);

        return peliculaRepository.save(pelicula);
    }

    public Pelicula actualizar(Long id, Pelicula peliculaActualizada) {

        //Antes de setear los valores en una variable nueva, verificamos que tengamos un registro existente
        Pelicula pelicula = peliculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Película no encontrada"));

        //Seteamos valores del registro existente
        pelicula.setNombre(peliculaActualizada.getNombre());
        pelicula.setGenero(peliculaActualizada.getGenero());
        pelicula.setFechaEstreno(peliculaActualizada.getFechaEstreno());

        Long directorId = peliculaActualizada.getDirector().getId();

        //Corroboramos informacion del director asociado (Solo por posibles registros incompletos)
        Director director = directorRepository.findById(directorId)
                .orElseThrow(() -> new RuntimeException("Director no encontrado"));

        pelicula.setDirector(director);

        return peliculaRepository.save(pelicula);
    }

    public void eliminar(Long id) {
        peliculaRepository.deleteById(id);
    }
}