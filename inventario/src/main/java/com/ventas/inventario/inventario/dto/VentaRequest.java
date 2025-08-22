package com.ventas.inventario.inventario.dto;

import java.util.List;

public class VentaRequest {
    private List<VentaDTO> items;
    private Double total;

    public List<VentaDTO> getItems() {
        return items;
    }

    public void setItems(List<VentaDTO> items) {
        this.items = items;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }
}
