package com.seccionc.LSP;

import com.seccionc.DIP.Pago;

public class PagoPayPal implements Pago {
    private boolean loggedIn;
    
    public void login() {
        this.loggedIn = true;
    }
    
    public void realizarCobro(double monto) {
        if (!loggedIn) {
            throw new IllegalStateException("Debe iniciar sesion en PayPal");
        }
        System.out.println("Cobro con PayPal: $" + monto);
    }
}

