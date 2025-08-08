package org.practica.apiguntex.repository;

import org.practica.apiguntex.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository<Libro, Long> {


    Optional<Libro> findByTituloContainsIgnoreCase(String titulo);

    @Query("SELECT l FROM Libro l JOIN    l.autores a")
    List<Libro> EncontrarTodosLosLibrosRegistrados();

    @Query("SELECT l FROM Libro l WHERE l.idioma LIKE %:buscarIdioma%")
    List<Libro> encontrarIdiomaDelLibro(String buscarIdioma);
}
