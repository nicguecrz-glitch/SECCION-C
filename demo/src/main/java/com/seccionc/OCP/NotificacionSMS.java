package com.seccionc.OCP;

public class NotificacionSMS implements Notificacion {
    public void notificar(String mensaje) {
        System.out.println("SMS: " + mensaje);
    }
}

