package com.muebleria.muebleria_api.service.decorator;


public class CojinesSedaDecorator extends MuebleDecorator {

    private static final double PRECIO_COJINES = 25000;
    private static final String DESC_COJINES = " (con Cojines de Seda)";

    public CojinesSedaDecorator(Cotizable muebleDecorado) {
        super(muebleDecorado);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + DESC_COJINES;
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + PRECIO_COJINES;
    }
}