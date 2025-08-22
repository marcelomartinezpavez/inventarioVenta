package com.ventas.inventario.inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ventas.inventario.inventario.model.DetalleVenta;

public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {}