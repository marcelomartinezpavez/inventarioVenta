package com.ventas.inventario.inventario.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@JsonIgnoreProperties({ "hibernateLazyInitializer" })
@Entity
@Table(name = "venta")

public class Venta implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "total")
    private Double total; // cálculo automático: cantidad * precioUnitario

    @Column(name = "fechaVenta")
    private LocalDateTime fechaVenta;

    @Column(name = "tokenWebpay")
    private String tokenWebpay;

    @Column(name = "estadoPago")
    private String estadoPago; // PENDIENTE, PAGADO, FALLIDO

    @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleVenta> detalles;

    public void setId(Long id) {
        this.id = id;
    }

    public void setFechaVenta(LocalDateTime fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getFechaVenta() {
        return fechaVenta;
    }

    public Double getTotal() {
        return total;
    }

    public List<DetalleVenta> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleVenta> detalles) {
        this.detalles = detalles;
    }

    /**
     * @return String return the tokenWebpay
     */
    public String getTokenWebpay() {
        return tokenWebpay;
    }

    /**
     * @param tokenWebpay the tokenWebpay to set
     */
    public void setTokenWebpay(String tokenWebpay) {
        this.tokenWebpay = tokenWebpay;
    }

    public String getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(String estadoPago) {
        this.estadoPago = estadoPago;
    }

}