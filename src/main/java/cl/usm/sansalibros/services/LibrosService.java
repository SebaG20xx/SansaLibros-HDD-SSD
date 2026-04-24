package cl.usm.sansalibros.services;

import cl.usm.sansalibros.entities.Libro;

import java.util.List;

public interface LibrosService {

    List<Libro> listar(String search);

    List<Libro> listarPorAutor(String autor);

    Libro crear(Libro libro);
}
