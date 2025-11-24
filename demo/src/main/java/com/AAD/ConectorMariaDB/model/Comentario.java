package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.*;
@Entity
@Table(name = "comentario")
public class Comentario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idComentario")
    private Integer id;

    @Column(columnDefinition = "TEXT")
    private String contenido;

    private String emailUsuario;

    private Integer idPelicula;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id =
            id; }
    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido =
            contenido; }
    public String getEmailUsuario() { return emailUsuario; }
    public void setEmailUsuario(String emailUsuario) { this.emailUsuario =
            emailUsuario; }
    public Integer getIdPelicula() { return idPelicula; }
    public void setIdPelicula(Integer idPelicula) { this.idPelicula =
            idPelicula; }
}
