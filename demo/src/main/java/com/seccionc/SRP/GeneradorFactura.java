package com.seccionc.SRP;

import com.seccionc.DIP.ServicioFactura;

public class GeneradorFactura implements ServicioFactura {
    public void generarFactura() {
        System.out.println("Generando factura");
    }
}

