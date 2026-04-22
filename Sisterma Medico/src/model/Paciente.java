package model;

public class Paciente extends Persona {

    private String historialClinico;

    public Paciente(String nombre, String identificacion, String historialClinico) {
        super(nombre, identificacion);
        this.historialClinico = historialClinico;
    }
}