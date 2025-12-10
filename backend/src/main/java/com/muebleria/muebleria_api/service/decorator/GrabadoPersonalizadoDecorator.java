package com.muebleria.muebleria_api.service.decorator;

public class GrabadoPersonalizadoDecorator extends MuebleDecorator {

    private static final double PRECIO_GRABADO = 22000;
    private static final String DESC_GRABADO = " (con Grabado Personalizado)";

    public GrabadoPersonalizadoDecorator(Cotizable muebleDecorado) {
        super(muebleDecorado);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + DESC_GRABADO;
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + PRECIO_GRABADO;
    }
}