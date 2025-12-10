package com.muebleria.muebleria_api.service.decorator;

public class ServicioArmadoDecorator extends MuebleDecorator {

    private static final double PRECIO_ARMADO = 12000;
    private static final String DESC_ARMADO = " (incluye Servicio de Armado)";

    public ServicioArmadoDecorator(Cotizable muebleDecorado) {
        super(muebleDecorado);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + DESC_ARMADO;
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + PRECIO_ARMADO;
    }
}