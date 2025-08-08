package org.practica.apiguntex.principal;
import org.practica.apiguntex.model.*;
import org.practica.apiguntex.repository.AutorRepository;
import org.practica.apiguntex.repository.LibroRepository;
import org.practica.apiguntex.service.ConsumoApi;
import org.practica.apiguntex.service.convierteDatos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class PrincipalBaseDeDatos {

    private Scanner entrada = new Scanner(System.in);
    private final String URL = "https://gutendex.com/books/";
    private final ConsumoApi consumoApi;
    private final convierteDatos convierteDatos;
    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    @Autowired
    public PrincipalBaseDeDatos(LibroRepository libroRepository,
                                AutorRepository autorRepository,
                                ConsumoApi consumoApi,
                                convierteDatos convierteDatos) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
        this.consumoApi = consumoApi;
        this.convierteDatos = convierteDatos;
    }

    public void MuestraMenu(){

        var opcion = -1;
        do{
            System.out.println("Digite una opcion");
            var menu = """
                    1.Buscar libro por titulo
                    2. listar libros registrados
                    3. listar autores registrados
                    4. listar autores vivos en un año determinado
                    5. listar libros por idioma
                    0. salir
                    """;
            System.out.println(menu);
             opcion = entrada.nextInt();


             switch (opcion){
                 case 1:
                     BuscarLibroPorTitulo();
                     break;
                 case 2:
                     ListarLibrosRegistrados();
                     break;
                 case 3:
                     ListarAutoresRegistrados();
                     break;
                 case 4:
                     ListarAutoresVivosEnUnAnio();
                     break;
                 case 5:
                     ListarLibrosPorIdioma();
                     break;
                 default:
                     System.out.println("Digite una opcion valida");

             }



        }while(opcion != 0);




    }
    private void menuListarLibrosPorIdioma() {
        System.out.println("""
                1.ES Español
                2. EN Inglés
                3. FR Francés
                4. PR Portugués
                0. Salir""");
    }

    private void ListarLibrosPorIdioma() {


        var idioma= "";



        var opcion = -1;
        while(opcion !=  0){

            menuListarLibrosPorIdioma();
            opcion = entrada.nextInt();


            switch (opcion){
                case 1:
                    idioma = "es";
                    break;
                case 2:
                    idioma = "en";
                    break;
                case 3:
                    idioma = "fr";
                    break;
                case 4:
                    idioma = "pr";
                    break;
                case 0:
                    System.out.println("Saliendo del menu de idiomas");
                    return;
                default:
                    System.out.println("Digite una opcion valida");
                    break;
            }
            List<Libro> libros = libroRepository.encontrarIdiomaDelLibro(idioma);

            if(libros.isEmpty()){
                System.out.println("No hay libros registrados en el idioma " + idioma);
            }else{
                libros.forEach(libro -> {
                    System.out.println("Titulo: " + libro.getTitulo() + "\n" +
                            "Idioma: " + libro.getIdioma() + "\n" +
                            "Autores: " + libro.getAutores().stream().map(Autor::getNombre).toList() + "\n" +
                            "---------------------");
                });
            }
        }


    }

    private void ListarAutoresVivosEnUnAnio() {

        entrada.nextLine();
        System.out.println("Digite el año en el que desea buscar autores vivos");
        var anio = entrada.nextInt();


        List<Autor> autores = autorRepository.EncontrarAutoresVivosEnUnanio(anio);


        if (autores == null || autores.isEmpty()) {
            System.out.println("No hay autores vivos en el año " + anio);
        } else{
            autores.forEach(autor ->
                    System.out.println("Nombre autor: " + autor.getNombre() + "\n" +
                            "Fecha nacimiento: " + autor.getFechaNacimiento() + "\n" +
                            "Fecha fallecimiento: " + (autor.getFechaFallecimiento() != null ? autor.getFechaFallecimiento() : "Vivo") + "\n" +
                            "---------------------")
            );
        }



    }

    private void ListarAutoresRegistrados() {

        List<Autor> autores = autorRepository.encontrarTodosLosAutoresRegistrados();

        if(autores.isEmpty()) {
            System.out.println("No hay autores registrados en la base de datos.");
        }else{

            autores.stream().forEach(autor -> {
                System.out.println("----AUTOR-----"+"\n"+
                        "Nombre autor"+autor.getNombre()+"\n"+
                        "Fecha nacimiento: "+ autor.getFechaNacimiento()+"\n"+
                        "Fecha fallecimiento: "+ autor.getFechaFallecimiento()+"\n");


                System.out.println("Libros escritos por el autor: ");
                autor.getLibros().stream().forEach(libro -> {
                    System.out.println("Titulo: " + libro.getTitulo() + "\n" +
                            "Idioma: " + libro.getIdioma() + "\n" +
                            "---------------------");
                });


            });

        }





    }

    private void ListarLibrosRegistrados() {

        List<Libro> libros = libroRepository.EncontrarTodosLosLibrosRegistrados();

        if(libros.isEmpty()){
            System.out.println("No hay libros registrados en la base de datos.");
        }else{
            libros.stream().forEach(libro -> {
                System.out.println(" ---------LIBRO ----"+"\n"+
                        "Titulo "+ libro.getTitulo()+"\n"+
                        "Autores: "+ libro.getAutores()+"\n"+
                        "Idioma: "+ libro.getIdioma()+"\n"+
                        "---------------------");
            });
        }


    }

    private void BuscarLibroPorTitulo() {
        entrada.nextLine();
        System.out.println("Digite el titulo del libro que desea buscar");

        var nombreLibro = entrada.nextLine();



        String query = nombreLibro;
        String urlBusqueda = URL + "?search=" + query;
        var json = consumoApi.obtenerdatos(urlBusqueda);

        Libros librosApi = convierteDatos.obtenerDatos(json, Libros.class);

        if (librosApi != null && !librosApi.resultado().isEmpty()) {
            datosLibro primerLibro = librosApi.resultado().get(0);

            System.out.println("Libro encontrado en la API : " + primerLibro.titulo());


            guardarLibroDesdeDto(primerLibro);

            System.out.println("Libro guardado en la base de datos.");
        } else {
            System.out.println("No se encontró el libro en la API para: " + nombreLibro);
        }



    }

    private void guardarLibroDesdeDto(datosLibro dtoLibro) {
        Optional<Libro> libroExistente = libroRepository.findByTituloContainsIgnoreCase(dtoLibro.titulo());
        Libro libro;
        if(libroExistente.isPresent()){
            libro  = libroExistente.get();

        }else{
            libro = new Libro();
            libro.setTitulo(dtoLibro.titulo());
            libro.setIdioma(dtoLibro.idiomas() !=  null && !dtoLibro.idiomas().isEmpty() ? dtoLibro.idiomas().get(0) : "Desconocido");
        }

        List<Autor> autorEntidad = dtoLibro.autores().stream()
                .map(autor -> {

                    Optional<Autor> autorExiste = autorRepository.findByNombreIgnoreCase(autor.nombre());
                if(autorExiste.isPresent()){
                    return autorExiste.get();
                }else{
                    Autor autorNuevo = new Autor();
                    autorNuevo.setNombre(autor.nombre());
                    autorNuevo.setFechaNacimiento(autor.fechaNacimiento());
                    autorNuevo.setFechaFallecimiento(autor.fechaFallecimiento());
                    autorNuevo.setLibros(new ArrayList<>());
                    return autorNuevo;
                }
                }).toList();

        libro.setAutores(autorEntidad);
        autorEntidad.forEach(autor ->{
            if(autor.getLibros() == null){
                autor.setLibros(new ArrayList<>());
            }
            if(!autor.getLibros().contains(libro)){
                autor.getLibros().add(libro);
            }
        });
    libroRepository.save(libro);

    }



}
