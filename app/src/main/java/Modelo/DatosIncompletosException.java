package Modelo;

public class DatosIncompletosException extends Exception {
    public DatosIncompletosException() {

        super("Complete todos los datos, por favor.");
    }
}
