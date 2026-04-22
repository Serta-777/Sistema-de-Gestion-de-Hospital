package service;

import interfaces.Notificador;

public class SMSNotificador implements Notificador {

    @Override
    public void enviarNotificacion() {
        System.out.println("SMS enviado");
    }
}