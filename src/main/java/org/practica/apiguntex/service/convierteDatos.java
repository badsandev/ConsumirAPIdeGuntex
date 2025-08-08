package org.practica.apiguntex.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

@Service
public class convierteDatos implements IconvierteDatos {

    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public <T> T obtenerDatos(String json, Class<T> clase) {

        if (json == null || json.trim().isEmpty()) {
            throw new IllegalArgumentException("El contenido JSON no puede ser null o vacío");
        }

        try {
            System.out.println("JSON recibido: " + json.substring(0, Math.min(200, json.length())) + "...");
            return objectMapper.readValue(json, clase);
        } catch (JsonMappingException e) {
            System.err.println("Error de mapeo JSON: " + e.getMessage());
            throw new RuntimeException("Error al convertir los datos: " + e.getMessage(), e);
        } catch (JsonProcessingException e) {
            System.err.println("Error de procesamiento JSON: " + e.getMessage());
            throw new RuntimeException("Error al procesar JSON: " + e.getMessage(), e);
        }
    }
}