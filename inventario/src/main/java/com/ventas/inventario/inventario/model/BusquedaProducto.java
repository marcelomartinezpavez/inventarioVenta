package com.ventas.inventario.inventario.model;

import java.time.LocalDateTime;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class BusquedaProducto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "terminoBusqueda")
    private String terminoBusqueda;

    @Column(name = "fechaBusqueda")
    private LocalDateTime fechaBusqueda;

    /**
     * @return Long return the id
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return String return the terminoBusqueda
     */
    public String getTerminoBusqueda() {
        return terminoBusqueda;
    }

    /**
     * @param terminoBusqueda the terminoBusqueda to set
     */
    public void setTerminoBusqueda(String terminoBusqueda) {
        this.terminoBusqueda = terminoBusqueda;
    }

    /**
     * @return LocalDateTime return the fechaBusqueda
     */
    public LocalDateTime getFechaBusqueda() {
        return fechaBusqueda;
    }

    /**
     * @param fechaBusqueda the fechaBusqueda to set
     */
    public void setFechaBusqueda(LocalDateTime fechaBusqueda) {
        this.fechaBusqueda = fechaBusqueda;
    }

}
