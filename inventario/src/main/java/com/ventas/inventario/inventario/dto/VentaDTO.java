package com.ventas.inventario.inventario.dto;

public class VentaDTO {

    private Long productoId;
    private Double cantidad;
    
    public Long getProductoId() {
        return productoId;
    }
    public Double getCantidad() {
        return cantidad;
    }
    public void setProductoId(Long productoId) {
        this.productoId = productoId;
    }
    public void setCantidad(Double cantidad) {
        this.cantidad = cantidad;
    }

    
}
