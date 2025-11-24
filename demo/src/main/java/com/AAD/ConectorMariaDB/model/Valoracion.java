package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.*;
@Entity
@Table(name = "valoracion")
public class Valoracion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idValoracion")
    private Integer id;
    private String emailUsuario;
    private Integer idPelicula;
    private Integer puntuacion;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getEmailUsuario() { return emailUsuario; }
    public void setEmailUsuario(String emailUsuario) { this.emailUsuario =
            emailUsuario; }
    public Integer getIdPelicula() { return idPelicula; }
    public void setIdPelicula(Integer idPelicula) { this.idPelicula =
            idPelicula; }
    public Integer getPuntuacion() { return puntuacion; }
    public void setPuntuacion(Integer puntuacion) { this.puntuacion =
            puntuacion; }
}
