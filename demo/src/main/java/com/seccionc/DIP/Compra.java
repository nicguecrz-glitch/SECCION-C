package com.seccionc.DIP;

import java.util.ArrayList;
import java.util.List;

import com.seccionc.OCP.Notificacion;

public class Compra {
    private Pago pago;
    private Notificacion notificacion;
    private ServicioImpuestos servicioImpuestos;
    private ServicioFactura servicioFactura;
    private List<ItemCompra> items;    
    public Compra(Pago pago, 
                  Notificacion notificacion,
                  ServicioImpuestos servicioImpuestos,
                  ServicioFactura servicioFactura) {
        this.pago = pago;
        this.notificacion = notificacion;
        this.servicioImpuestos = servicioImpuestos;
        this.servicioFactura = servicioFactura;
        this.items = new ArrayList<>();
    }
    
    public void agregarArticulo(ItemCompra item) {
        items.add(item);
    }
    
    public void removerArticulo(ItemCompra item) {
        items.remove(item);
    }
}

