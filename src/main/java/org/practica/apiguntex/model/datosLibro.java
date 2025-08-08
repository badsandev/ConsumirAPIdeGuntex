package org.practica.apiguntex.model;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record datosLibro(
    @JsonAlias("id") Integer id,
    @JsonAlias("title") String titulo,
    @JsonAlias("authors") List<datosAutor> autores,
    @JsonAlias("download_count") Integer descargas,
    @JsonAlias("languages") List<String> idiomas

) {



}
