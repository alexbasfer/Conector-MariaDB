package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name = "disponibilidad")
public class Disponibilidad {
    @EmbeddedId
    private DisponibilidadId id;
    private BigDecimal precio;
    public DisponibilidadId getId() { return id; }
    public void setId(DisponibilidadId id) { this.id = id; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
}
