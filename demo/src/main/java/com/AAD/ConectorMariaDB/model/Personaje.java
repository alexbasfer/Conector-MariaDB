package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.*;


@Entity
@Table(name = "personaje")
public class Personaje {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPersonaje")
    private Integer id;


    private String nombre;
    private String identidadHumana;


    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getIdentidadHumana() { return identidadHumana; }
    public void setIdentidadHumana(String identidadHumana) { this.identidadHumana = identidadHumana; }
}