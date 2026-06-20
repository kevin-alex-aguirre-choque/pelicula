package com.practica.pelicula.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "peliculas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String director;

    @Column(name = "anio_lanzamiento")
    private Integer anioLanzamiento;

    @Column(nullable = false)
    private String genero;

    @Column(columnDefinition = "TEXT")
    private String sinopsis;
}