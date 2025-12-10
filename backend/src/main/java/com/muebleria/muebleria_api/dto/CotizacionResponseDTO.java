package com.muebleria.muebleria_api.dto;

public class CotizacionResponseDTO {

    private String descripcionFinal;
    private double precioTotal;

    public CotizacionResponseDTO(String descripcionFinal, double precioTotal) {
        this.descripcionFinal = descripcionFinal;
        this.precioTotal = precioTotal;
    }

    public String getDescripcionFinal() {
        return descripcionFinal;
    }

    public void setDescripcionFinal(String descripcionFinal) {
        this.descripcionFinal = descripcionFinal;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }
}