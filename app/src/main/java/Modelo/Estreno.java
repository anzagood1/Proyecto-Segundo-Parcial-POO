package Modelo;

public class Estreno implements Comparable<Estreno>{
    int idPelicula;
    String titulo;
    String fecha;

    public Estreno(int idPelicula, String titulo, String fecha) {
        this.idPelicula = idPelicula;
        this.titulo = titulo;
        this.fecha = fecha;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getIdPelicula() {
        return idPelicula;
    }

    public void setIdPelicula(int idPelicula) {
        this.idPelicula = idPelicula;
    }

    @Override
    public int compareTo(Estreno otro){
        return this.titulo.compareToIgnoreCase(otro.titulo);
    }
}