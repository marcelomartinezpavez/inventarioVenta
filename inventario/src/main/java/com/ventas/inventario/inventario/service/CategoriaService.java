package com.ventas.inventario.inventario.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.ventas.inventario.inventario.model.Categoria;
import com.ventas.inventario.inventario.model.Producto;

public interface CategoriaService {

    ResponseEntity getAllCategorias();

}
