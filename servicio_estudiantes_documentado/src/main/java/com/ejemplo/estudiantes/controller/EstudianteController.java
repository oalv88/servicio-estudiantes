package com.ejemplo.estudiantes.controller;

import com.ejemplo.estudiantes.dto.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;

/**
 * Controlador REST que expone el servicio web para obtener estudiantes.
 */
@RestController
public class EstudianteController {

    /**
     * Endpoint GET que devuelve un objeto JSON con la lista de estudiantes.
     * @return RespuestaEstudiantesDTO con status, mensaje y lista de alumnos.
     */
    @GetMapping("/api/estudiantes")
    public RespuestaEstudiantesDTO obtenerEstudiantes() {

        // Dirección del estudiante 1
        DireccionDTO dir1 = new DireccionDTO();
        dir1.setCalle("Av. Siempre Viva 123");
        dir1.setColonia("Centro");
        dir1.setCiudad("Ciudad de México");

        // Estudiante 1
        EstudianteDTO est1 = new EstudianteDTO();
        est1.setNumeroControl(12345);
        est1.setNombre("Omar Alvarez");
        est1.setEmail("omar.alvarez@example.com");
        est1.setDireccion(dir1);
        est1.setTelefono("555-123-4567");

        // Dirección del estudiante 2
        DireccionDTO dir2 = new DireccionDTO();
        dir2.setCalle("Calle Reforma 456");
        dir2.setColonia("Juárez");
        dir2.setCiudad("Ciudad de México");

        // Estudiante 2
        EstudianteDTO est2 = new EstudianteDTO();
        est2.setNumeroControl(12346);
        est2.setNombre("Ana Pérez");
        est2.setEmail("ana.perez@example.com");
        est2.setDireccion(dir2);
        est2.setTelefono("555-987-6543");

        // Crear objeto de respuesta
        RespuestaEstudiantesDTO resp = new RespuestaEstudiantesDTO();
        resp.setStatusCode(200);
        resp.setMessage("Lista de estudiantes obtenida correctamente");
        resp.setStudents(Arrays.asList(est1, est2));

        return resp;
    }
}
