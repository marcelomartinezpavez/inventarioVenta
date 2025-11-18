package com.ventas.inventario.inventario.service;

import java.util.List;
import java.util.Optional;

import com.ventas.inventario.inventario.dto.VentaRequest;
import com.ventas.inventario.inventario.model.Venta;

import jakarta.transaction.Transactional;

public interface VentaService {

    @Transactional
    Venta registrarVenta(VentaRequest request);

    List<Venta> listarVentas();

    Optional<Venta> buscarPorId(Long id);

    Venta buscarPorToken(String token);

    void guardar(Venta venta);

}
