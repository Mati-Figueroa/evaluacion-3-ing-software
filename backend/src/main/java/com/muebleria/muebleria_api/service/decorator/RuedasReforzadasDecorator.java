package com.muebleria.muebleria_api.service.decorator;

public class RuedasReforzadasDecorator extends MuebleDecorator {

    private static final double PRECIO_RUEDAS = 18000;
    private static final String DESC_RUEDAS = " (con Ruedas Reforzadas)";

    public RuedasReforzadasDecorator(Cotizable muebleDecorado) {
        super(muebleDecorado);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + DESC_RUEDAS;
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + PRECIO_RUEDAS;
    }
}