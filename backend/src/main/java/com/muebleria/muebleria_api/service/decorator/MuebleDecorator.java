package com.muebleria.muebleria_api.service.decorator;

public abstract class MuebleDecorator implements Cotizable {

    protected Cotizable muebleDecorado;

    public MuebleDecorator(Cotizable muebleDecorado) {
        this.muebleDecorado = muebleDecorado;
    }
    
    @Override
    public String getDescripcion() {
        return muebleDecorado.getDescripcion();
    }

    @Override
    public double getPrecio() {
        return muebleDecorado.getPrecio();
    }
}