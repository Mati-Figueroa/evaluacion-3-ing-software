package com.muebleria.muebleria_api.service.decorator;

import com.muebleria.muebleria_api.model.Mueble;

public class MuebleBaseCotizable implements Cotizable {

    private Mueble mueble;

    public MuebleBaseCotizable(Mueble mueble) {
        this.mueble = mueble;
    }

    @Override
    public String getDescripcion() {
        return mueble.getNombreMueble();
    }

    @Override
    public double getPrecio() {
        return mueble.getPrecioBase();
    }
}