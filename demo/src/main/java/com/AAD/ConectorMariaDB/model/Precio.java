package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.*;
import java.math.BigDecimal;


@Entity
@Table(name = "precio")
public class Precio {
    @Id
    private BigDecimal precio;


    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
}