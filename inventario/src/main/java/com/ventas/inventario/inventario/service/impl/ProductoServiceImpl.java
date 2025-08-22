package com.ventas.inventario.inventario.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ventas.inventario.inventario.model.Producto;
import com.ventas.inventario.inventario.repository.ProductoRepository;
import com.ventas.inventario.inventario.service.ProductoService;

@Service
public class ProductoServiceImpl implements ProductoService{

    @Autowired
    ProductoRepository productoRepository;

    public ResponseEntity getAll(){
        System.out.println("getAll");
        try {
            List<Producto> resp = productoRepository.findAll();

            return new ResponseEntity(resp, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity createProducto(Producto newProducto){
        productoRepository.save(newProducto);
        return new ResponseEntity(newProducto, HttpStatus.OK);

    }

    public Optional<Producto> buscarPorId(Long id) {
        return productoRepository.findById(id);
    }

    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }

}
