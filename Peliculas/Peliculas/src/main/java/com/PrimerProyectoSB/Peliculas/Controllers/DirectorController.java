package com.PrimerProyectoSB.Peliculas.Controllers;

import com.PrimerProyectoSB.Peliculas.Models.Director;
import com.PrimerProyectoSB.Peliculas.Services.DirectorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/directores")
public class DirectorController {

    private final DirectorService directorService;

    public DirectorController(DirectorService directorService) {
        this.directorService = directorService;
    }

    @GetMapping
    public List<Director> listar() {
        return directorService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Director obtener(@PathVariable Long id) {
        return directorService.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Director no encontrado"));
    }

    @PostMapping
    public Director crear(@RequestBody Director director) {
        return directorService.guardar(director);
    }

    @PutMapping("/{id}")
    public Director actualizar(@PathVariable Long id,
                               @RequestBody Director director) {
        return directorService.actualizar(id, director);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        directorService.eliminar(id);
    }
}
