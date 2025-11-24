package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.time.LocalDate;
@Embeddable
public class DisponibilidadId implements Serializable {
    private Integer idPelicula;
    private Integer idPlataforma;
    private java.sql.Date fechaAlta; // se puede usar java.sql.Date
    public Integer getIdPelicula() { return idPelicula; }
    public void setIdPelicula(Integer idPelicula) { this.idPelicula =
            idPelicula; }
    public Integer getIdPlataforma() { return idPlataforma; }
    public void setIdPlataforma(Integer idPlataforma) { this.idPlataforma =
            idPlataforma; }
    public java.sql.Date getFechaAlta() { return fechaAlta; }
    public void setFechaAlta(java.sql.Date fechaAlta) { this.fechaAlta =
            fechaAlta; }
}