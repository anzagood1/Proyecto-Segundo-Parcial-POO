package Modelo;

import java.io.Serializable;

public class Pago implements Serializable {
    private static int contadorPagos = 0;
    private int idPago;

    private int idFuncion;

    private String nombre;

    private long numeroTarjeta;

    private String tipo;

    private int numeroDeEntradas;

    private double totalPagar;

    public Pago(int idFuncion, String nombre, long numeroTarjeta, String tipo, int numeroDeEntradas, double totalPagar) {
        idPago = contadorPagos + 1;
        this.idFuncion = idFuncion;
        this.nombre = nombre;
        this.numeroTarjeta = numeroTarjeta;
        this.tipo = tipo;
        this.numeroDeEntradas = numeroDeEntradas;
        this.totalPagar = totalPagar;
        contadorPagos++;

    }

    public int getIdPago() {
        return idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public int getIdFuncion() {
        return idFuncion;
    }

    public void setIdFuncion(int idFuncion) {
        this.idFuncion = idFuncion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public long getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(int numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getNumeroDeEntradas() {
        return numeroDeEntradas;
    }

    public void setNumeroDeEntradas(int numeroDeEntradas) {
        this.numeroDeEntradas = numeroDeEntradas;
    }

    public double getTotalPagar() {
        return totalPagar;
    }

    public void setTotalPagar(double totalPagar) {
        this.totalPagar = totalPagar;
    }

    @Override
    public String toString() {
        return idPago + "," + idFuncion + "," + nombre + "," + numeroTarjeta + "," + tipo + "," + numeroDeEntradas + "," + totalPagar;
    }
}
