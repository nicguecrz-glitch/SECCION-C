package com.seccionc.LSP;

import com.seccionc.DIP.Pago;

public class PagoTarjeta implements Pago {
    public void realizarCobro(double monto) {
        System.out.println("Cobro con tarjeta: $" + monto);
    }
}

