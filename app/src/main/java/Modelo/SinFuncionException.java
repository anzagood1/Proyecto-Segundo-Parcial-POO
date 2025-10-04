package Modelo;

public class SinFuncionException extends RuntimeException {
    public SinFuncionException() {
        super("No hay funciones en la fecha seleccionada.");
    }

}
