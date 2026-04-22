package Main;

import model.*;
import model.Factura;
import service.EmailNotificador;

public class Main {
    public static void main(String[] args) {

        Paciente p = new Paciente("Juan", "123", "Sin historial");
        Medico m = new Medico("Dr. Pérez", "456", "General");

        Cita cita = new Cita(p, m);
        cita.agendar();

        m.diagnosticar();
        m.recetar();

        Factura f = new Factura(50000);
        f.procesarPago();

        EmailNotificador noti = new EmailNotificador();
        noti.enviarNotificacion();
    }
}