package cl.usm.sansalibros.controllers;

import cl.usm.sansalibros.entities.Libro;
import cl.usm.sansalibros.services.LibrosService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LibrosController {

    @Autowired
    private LibrosService librosService;

    @GetMapping("/libros")
    public ResponseEntity<List<Libro>> listar(@RequestParam(value = "search", required = false) String search) {
        return ResponseEntity.ok(librosService.listar(search));
    }

    @GetMapping("/libros/{autor}")
    public ResponseEntity<List<Libro>> listarPorAutor(@PathVariable String autor) {
        return ResponseEntity.ok(librosService.listarPorAutor(autor));
    }

    @PostMapping("/crearLibro")
    public ResponseEntity<Libro> crear(@Valid @RequestBody Libro libro) {
        Libro creado = librosService.crear(libro);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }
}
