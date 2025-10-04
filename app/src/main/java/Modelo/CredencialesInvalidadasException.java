package Modelo;

public class CredencialesInvalidadasException extends Exception{
    public CredencialesInvalidadasException(){
        super("Usuario o contraseña incorrectos. Inténtelo de nuevo");
    }
}