package com.muebleria.muebleria_api.dto;

public class VentaItemDTO {

    private Long muebleId;
    private int cantidad;

    public Long getMuebleId() {
        return muebleId;
    }
    public void setMuebleId(Long muebleId) {
        this.muebleId = muebleId;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}