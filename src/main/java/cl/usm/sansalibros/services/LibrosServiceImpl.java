package cl.usm.sansalibros.services;

import cl.usm.sansalibros.entities.Libro;
import cl.usm.sansalibros.repositories.LibrosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibrosServiceImpl implements LibrosService {

    @Autowired
    private LibrosRepository librosRepository;

    @Override
    public List<Libro> listar(String search) {
        if (search == null || search.isBlank()) {
            return librosRepository.findAll();
        }
        return librosRepository.findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(search, search);
    }

    @Override
    public List<Libro> listarPorAutor(String autor) {
        return librosRepository.findByAutor(autor);
    }

    @Override
    public Libro crear(Libro libro) {
        return librosRepository.insert(libro);
    }
}
