package model;

import interfaces.Agendable;

public class Cita implements Agendable {

    private Paciente paciente;
    private Medico medico;
    private model.EstadoCita estado;

    public Cita(Paciente paciente, Medico medico) {
        this.paciente = paciente;
        this.medico = medico;
        this.estado = model.EstadoCita.PROGRAMADA;
    }

    @Override
    public void agendar() {
        estado = model.EstadoCita.PROGRAMADA;
        System.out.println("Cita agendada");
    }

    @Override
    public void cancelar() {
        estado = model.EstadoCita.CANCELADA;
        System.out.println("Cita cancelada");
    }
}