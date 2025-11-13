package org.example.Peliculas;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Peli {
    private Integer id;
    private String titulo;
    private String genero;
    private Integer año;
    private String director;
}

