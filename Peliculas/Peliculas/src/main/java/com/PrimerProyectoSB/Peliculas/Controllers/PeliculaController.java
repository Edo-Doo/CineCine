package com.PrimerProyectoSB.Peliculas.Controllers;

import com.PrimerProyectoSB.Peliculas.Models.Pelicula;
import com.PrimerProyectoSB.Peliculas.Services.PeliculaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    private final PeliculaService peliculaService;

    public PeliculaController(PeliculaService peliculaService) {
        this.peliculaService = peliculaService;
    }

    @GetMapping
    public List<Pelicula> listar() {
        return peliculaService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public Pelicula obtener(@PathVariable Long id) {
        return peliculaService.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Película no encontrada"));
    }

    @PostMapping
    public Pelicula crear(@RequestBody Pelicula pelicula) {
        return peliculaService.guardar(pelicula);
    }

    @PutMapping("/{id}")
    public Pelicula actualizar(@PathVariable Long id,
                               @RequestBody Pelicula pelicula) {
        return peliculaService.actualizar(id, pelicula);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        peliculaService.eliminar(id);
    }
}
