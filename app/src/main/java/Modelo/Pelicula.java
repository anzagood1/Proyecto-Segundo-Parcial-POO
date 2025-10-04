package Modelo;

import java.io.Serializable;

public class Pelicula implements Serializable {
    private int idPelicula;
    private String titulo;
    private String duracion;
    private String nombreArchivoImagen;

    public Pelicula(int idPelicula, String titulo, String duracion, String nombreArchivoImagen) {
        this.idPelicula = idPelicula;
        this.titulo = titulo;
        this.duracion = duracion;
        this.nombreArchivoImagen = nombreArchivoImagen;
    }

    public int getIdPelicula() {
        return idPelicula;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDuracion() {
        return duracion;
    }

    public String getNombreArchivoImagen() {
        return nombreArchivoImagen;
    }
}
