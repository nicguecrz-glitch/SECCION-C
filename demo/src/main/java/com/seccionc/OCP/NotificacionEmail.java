package com.seccionc.OCP;

public class NotificacionEmail implements Notificacion {
    public void notificar(String mensaje) {
        System.out.println("Email: " + mensaje);
    }
}

