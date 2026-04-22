package model;

public class Medico extends Persona implements model.Diagnosticable, model.Recetable {

    private String especialidad;
    private Consultorio consultorio;

    public Medico(String nombre, String identificacion, String especialidad) {
        super(nombre, identificacion);
        this.especialidad = especialidad;
    }

    @Override
    public void diagnosticar() {
        System.out.println("Diagnóstico realizado");
    }

    @Override
    public void recetar() {
        System.out.println("Receta creada");
    }
}