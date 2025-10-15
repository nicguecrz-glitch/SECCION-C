package com.seccionc.OCP;

public class NotificacionSignal implements Notificacion {
    public void notificar(String mensaje) {
        System.out.println("Signal: " + mensaje);
    }
}
