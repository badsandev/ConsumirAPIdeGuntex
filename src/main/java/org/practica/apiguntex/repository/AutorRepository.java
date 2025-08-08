package org.practica.apiguntex.repository;

import org.practica.apiguntex.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AutorRepository extends JpaRepository<Autor, Long> {


    Optional<Autor> findByNombreIgnoreCase(String nombre);


    @Query("SELECT a FROM Autor a JOIN a.libros l")
    List<Autor> encontrarTodosLosAutoresRegistrados();

    @Query("SELECT a FROM Autor a WHERE a.fechaNacimiento <= :anio AND a.fechaFallecimiento IS NOT NULL OR a.fechaFallecimiento > :anio")
    List<Autor> EncontrarAutoresVivosEnUnanio(Integer anio);

}
