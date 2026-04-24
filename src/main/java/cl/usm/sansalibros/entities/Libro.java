package cl.usm.sansalibros.entities;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "libros")
public class Libro {

    @NotBlank(message = "El Titulo es obligatorio")
    private String titulo;

    @NotBlank(message = "El Autor es obligatorio")
    private String autor;

    @Id
    @NotBlank(message = "El ISBN es obligatorio")
    @Size(min = 13, max = 13, message = "El ISBN debe tener largo 13")
    private String isbn;

    @Min(value = 11, message = "Paginas debe ser mayor que 10")
    private int paginas;

    @NotBlank(message = "La Categoria es obligatoria")
    private String categoria;
}
