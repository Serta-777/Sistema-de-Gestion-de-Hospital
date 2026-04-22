package service;

import interfaces.Notificador;

public class EmailNotificador implements Notificador {

    @Override
    public void enviarNotificacion() {
        System.out.println("Email enviado");
    }
}