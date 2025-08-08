package org.practica.apiguntex;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan("org.practica.apiguntex.model")
public class ApiGuntexApplicationApi implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(ApiGuntexApplicationApi.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("Aplicación iniciada correctamente");
    }
}