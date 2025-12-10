package com.muebleria.muebleria_api.dto;

import java.util.List;

public class VentaRequestDTO {

    private List<VentaItemDTO> items;

    public List<VentaItemDTO> getItems() {
        return items;
    }
    public void setItems(List<VentaItemDTO> items) {
        this.items = items;
    }
}