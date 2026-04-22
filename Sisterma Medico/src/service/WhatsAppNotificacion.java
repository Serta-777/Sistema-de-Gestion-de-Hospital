package service;

import interfaces.Notificador;

public class WhatsAppNotificacion implements Notificador {

    @Override
    public void enviarNotificacion() {
        System.out.println("WhatsApp enviado");
    }
}