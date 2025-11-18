package com.ventas.inventario.inventario.service.impl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ventas.inventario.inventario.model.BusquedaProducto;
import com.ventas.inventario.inventario.repository.BusquedaProductoRepository;
import com.ventas.inventario.inventario.service.BusquedaProductoService;

@Service
public class BusquedaProductoServiceImpl implements BusquedaProductoService {

    @Autowired
    private BusquedaProductoRepository repo;

    public void registrarBusqueda(String termino) {
        BusquedaProducto b = new BusquedaProducto();
        b.setTerminoBusqueda(termino);
        b.setFechaBusqueda(LocalDateTime.now());
        repo.save(b);
    }

}
