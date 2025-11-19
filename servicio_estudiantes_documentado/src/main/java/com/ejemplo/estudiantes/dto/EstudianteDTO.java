package com.ejemplo.estudiantes.dto;

/**
 * DTO que representa la información completa de un estudiante.
 */
public class EstudianteDTO {

    private int numeroControl;
    private String nombre;
    private String email;
    private DireccionDTO direccion;
    private String telefono;

    public int getNumeroControl(){ return numeroControl; }
    public void setNumeroControl(int n){ this.numeroControl = n; }

    public String getNombre(){ return nombre; }
    public void setNombre(String n){ this.nombre = n; }

    public String getEmail(){ return email; }
    public void setEmail(String e){ this.email = e; }

    public DireccionDTO getDireccion(){ return direccion; }
    public void setDireccion(DireccionDTO d){ this.direccion = d; }

    public String getTelefono(){ return telefono; }
    public void setTelefono(String t){ this.telefono = t; }
}
