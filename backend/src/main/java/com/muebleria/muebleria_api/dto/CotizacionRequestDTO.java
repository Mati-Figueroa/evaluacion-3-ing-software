package com.muebleria.muebleria_api.dto;

import java.util.List;

public class CotizacionRequestDTO {
    private List<CotizacionItemDTO> items;

    public List<CotizacionItemDTO> getItems() { return items; }
    public void setItems(List<CotizacionItemDTO> items) { this.items = items; }
}