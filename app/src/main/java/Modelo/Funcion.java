package Modelo;

import androidx.annotation.NonNull;
import androidx.core.text.util.LocalePreferences;

import java.io.Serializable;
import java.util.Date;

public class Funcion implements Serializable {
    private int idFuncion;
    private int idpelicula;
    private String fecha;
    private String hora;
    private String sala;

    public Funcion(int idfuncion, int idpelicula, String fecha, String hora, String sala) {
        this.idFuncion= idfuncion;
        this.idpelicula= idpelicula;
        this.fecha= fecha;
        this.hora= hora;
        this.sala= sala;
    }

    @Override
    public String toString() {
        return "Hora: "+hora+" , Sala: "+sala;
    }


    public String getSala() {
        return sala;
    }

    public void setSala(String sala) {
        this.sala = sala;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getIdpelicula() {
        return idpelicula;
    }

    public void setIdpelicula(int idpelicula) {
        this.idpelicula = idpelicula;
    }

    public int getIdfuncion() {
        return idFuncion;
    }

    public void setIdfuncion(int idfuncion) {
        this.idFuncion = idfuncion;
    }
}
