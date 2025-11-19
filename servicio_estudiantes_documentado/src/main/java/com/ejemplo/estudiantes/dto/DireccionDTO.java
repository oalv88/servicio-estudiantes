package com.ejemplo.estudiantes.dto;

/**
 * DTO que representa la dirección de un estudiante.
 */
public class DireccionDTO {
    private String calle;
    private String colonia;
    private String ciudad;

    public String getCalle(){ return calle; }
    public void setCalle(String calle){ this.calle = calle; }

    public String getColonia(){ return colonia; }
    public void setColonia(String colonia){ this.colonia = colonia; }

    public String getCiudad(){ return ciudad; }
    public void setCiudad(String ciudad){ this.ciudad = ciudad; }
}
