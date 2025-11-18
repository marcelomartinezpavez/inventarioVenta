package com.ventas.inventario.inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ventas.inventario.inventario.model.BusquedaProducto;

public interface BusquedaProductoRepository extends JpaRepository<BusquedaProducto, Long> {

}
