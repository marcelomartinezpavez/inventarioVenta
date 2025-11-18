package com.ventas.inventario.inventario.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ventas.inventario.inventario.model.Producto;
import com.ventas.inventario.inventario.service.BusquedaProductoService;
import com.ventas.inventario.inventario.service.ProductoService;

@Controller
@RequestMapping("/api/busqueda")
public class BuscarController {

    @Autowired
    private BusquedaProductoService busquedaProductoService;

    @Autowired
    private ProductoService productoService;

    @GetMapping("/buscar/{termino}")
    @CrossOrigin(origins = "*")
    public ResponseEntity<List<Producto>> buscar(@PathVariable String termino) {

        busquedaProductoService.registrarBusqueda(termino);
        List<Producto> resultados = productoService.buscarPorNombreOCategoria(termino);
        return ResponseEntity.ok(resultados);
    }

}
