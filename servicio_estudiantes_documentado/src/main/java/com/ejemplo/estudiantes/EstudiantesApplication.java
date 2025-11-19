package com.ejemplo.estudiantes;
/**
 * Clase principal que inicia la aplicación Spring Boot.
 */
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EstudiantesApplication {

    /**
     * Método principal que arranca la aplicación.
     */
    public static void main(String[] args) {
        SpringApplication.run(EstudiantesApplication.class, args);
    }
}
