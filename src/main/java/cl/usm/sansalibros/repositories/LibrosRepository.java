package cl.usm.sansalibros.repositories;

import cl.usm.sansalibros.entities.Libro;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LibrosRepository extends MongoRepository<Libro, String> {

    List<Libro> findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(String titulo, String autor);

    List<Libro> findByAutor(String autor);
}
