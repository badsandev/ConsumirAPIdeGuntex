package org.practica.apiguntex.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
@JsonIgnoreProperties(ignoreUnknown = true)
public record Libros(

        @JsonAlias("results") List<datosLibro> resultado
) {
}
