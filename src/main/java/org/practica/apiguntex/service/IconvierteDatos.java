package org.practica.apiguntex.service;

public interface IconvierteDatos {

    <T> T obtenerDatos(String json, Class<T> clase);


}
