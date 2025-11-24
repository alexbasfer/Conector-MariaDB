package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.*;


@Entity
@Table(name = "pelicula")
public class Pelicula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPelicula")
    private Integer id;
    private String titulo;
    private Integer anyo;


    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public Integer getAnyo() { return anyo; }
    public void setAnyo(Integer anyo) { this.anyo = anyo; }
}