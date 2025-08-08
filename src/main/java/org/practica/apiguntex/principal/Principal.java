package org.practica.apiguntex.principal;

import org.practica.apiguntex.model.Libro;
import org.practica.apiguntex.model.Libros;
import org.practica.apiguntex.model.datosLibro;
import org.practica.apiguntex.service.ConsumoApi;
import org.practica.apiguntex.service.convierteDatos;

import java.util.*;
import java.util.stream.Collectors;


public class Principal {
    private final String URL ="https://gutendex.com/books/";
    private ConsumoApi consumoApi = new ConsumoApi();
    private Scanner entrada = new Scanner(System.in);
    private convierteDatos convierteDatos = new convierteDatos();

    public void mostrarMenu(){

        System.out.println("Bienvenido a la API de Gutendex");




        System.out.println("Por favor, ingrese el titulo del libro que desea buscar: ");

        var nombreLibro = entrada.nextLine();
        var json = consumoApi.obtenerdatos(URL+"?"+"search"+"="+nombreLibro.replace(" ",""));



        var datos = convierteDatos.obtenerDatos(json, Libros.class);

        Optional<datosLibro> libroBuscado = datos.resultado().stream()
                        .filter(libro-> libro.titulo().toUpperCase().contains(nombreLibro.toUpperCase()))
                .findFirst();

        if(libroBuscado.isPresent()){
            System.out.println("Libro encontrado: " + libroBuscado.get());
        } else {
            System.out.println("No se encontró el libro con el título: " + nombreLibro);
        }
        System.out.println(datos);


        List<datosLibro> libros  = datos.resultado().stream().filter(libro -> libro.descargas() > 1000000)
                .limit(5).toList();

        json = consumoApi.obtenerdatos(URL);
        datos = convierteDatos.obtenerDatos(json, Libros.class);
        //datos.resultado().stream().limit(5).forEach(System.out::println);


        datos.resultado().stream().sorted(Comparator.comparing(datosLibro::descargas).reversed())
                .limit(10)
                .map(l -> l.titulo().toUpperCase())
                .forEach(System.out::println);


        DoubleSummaryStatistics est = datos.resultado().stream()
                .filter(libro -> libro.descargas() >0)
                .collect(Collectors.summarizingDouble(l -> l.descargas()));

        System.out.println("Total de descargas: " + est.getSum());
        System.out.println("Promedio de descargas: " + est.getAverage());
        System.out.println("Maximo de descargas: " + est.getMax());
        System.out.println("Minimo de descargas: " + est.getMin());








    }



}
