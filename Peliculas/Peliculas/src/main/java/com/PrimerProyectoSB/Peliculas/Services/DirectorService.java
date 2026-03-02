package com.PrimerProyectoSB.Peliculas.Services;

import com.PrimerProyectoSB.Peliculas.Models.Director;
import com.PrimerProyectoSB.Peliculas.Repositories.DirectorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DirectorService {

    private final DirectorRepository directorRepository;

    public DirectorService(DirectorRepository directorRepository) {
        this.directorRepository = directorRepository;
    }

    public List<Director> obtenerTodos() {
        return directorRepository.findAll();
    }

    public Optional<Director> obtenerPorId(Long id) {
        return directorRepository.findById(id);
    }

    public Director guardar(Director director) {
        return directorRepository.save(director);
    }

    public Director actualizar(Long id, Director directorActualizado) {

        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Director no encontrado"));

        director.setNombre(directorActualizado.getNombre());

        return directorRepository.save(director);
    }

    public void eliminar(Long id) {
        directorRepository.deleteById(id);
    }
}