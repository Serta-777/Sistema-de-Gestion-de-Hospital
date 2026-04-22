package model;

import interfaces.Pagable;

public class Factura implements Pagable {

    private double monto;

    public Factura(double monto) {
        this.monto = monto;
    }

    @Override
    public void procesarPago() {
        System.out.println("Pago realizado: $" + monto);
    }
}