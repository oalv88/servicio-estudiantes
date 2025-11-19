package com.ejemplo.estudiantes.dto;

import java.util.List;

/**
 * DTO que representa la respuesta completa del servicio web.
 */
public class RespuestaEstudiantesDTO {

    private int statusCode;
    private String message;
    private List<EstudianteDTO> students;

    public int getStatusCode(){ return statusCode; }
    public void setStatusCode(int s){ this.statusCode = s; }

    public String getMessage(){ return message; }
    public void setMessage(String m){ this.message = m; }

    public List<EstudianteDTO> getStudents(){ return students; }
    public void setStudents(List<EstudianteDTO> s){ this.students = s; }
}
