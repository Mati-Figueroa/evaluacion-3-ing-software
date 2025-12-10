package com.muebleria.muebleria_api.dto;

import java.util.List;

public class CotizacionItemDTO {
    private Long muebleId;
    private int cantidad;
    private List<String> variaciones;

    public Long getMuebleId() { return muebleId; }
    public void setMuebleId(Long muebleId) { this.muebleId = muebleId; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public List<String> getVariaciones() { return variaciones; }
    public void setVariaciones(List<String> variaciones) { this.variaciones = variaciones; }
}