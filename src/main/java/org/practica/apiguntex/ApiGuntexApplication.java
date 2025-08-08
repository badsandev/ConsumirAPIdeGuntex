package org.practica.apiguntex;

import org.practica.apiguntex.principal.Principal;
import org.practica.apiguntex.principal.PrincipalBaseDeDatos;
import org.practica.apiguntex.repository.AutorRepository;
import org.practica.apiguntex.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan("org.practica.apiguntex.model")
public class ApiGuntexApplication implements CommandLineRunner {

    @Autowired
    private PrincipalBaseDeDatos principal;



    public static void main(String[] args) {
        SpringApplication.run(ApiGuntexApplication.class, args); // corregido
    }

    @Override
    public void run(String... args) {
        principal.MuestraMenu(); // Spring ya inyectó todas las dependencias
    }
}
