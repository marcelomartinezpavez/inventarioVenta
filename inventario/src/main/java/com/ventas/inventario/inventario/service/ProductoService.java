package com.ventas.inventario.inventario.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.ventas.inventario.inventario.model.Producto;

public interface ProductoService {

    ResponseEntity getAll();

    ResponseEntity createProducto(Producto newProducto);

    Optional<Producto> buscarPorId(Long id);

    void eliminarProducto(Long id);

    List<Producto> buscarPorNombreOCategoria(String termino);

}
