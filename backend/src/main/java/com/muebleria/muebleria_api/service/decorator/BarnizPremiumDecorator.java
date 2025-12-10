package com.muebleria.muebleria_api.service.decorator;

public class BarnizPremiumDecorator extends MuebleDecorator {

    private static final double PRECIO_BARNIZ = 15000;
    private static final String DESC_BARNIZ = " (con Barniz Premium)";

    public BarnizPremiumDecorator(Cotizable muebleDecorado) {
        super(muebleDecorado);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + DESC_BARNIZ;
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + PRECIO_BARNIZ;
    }
}