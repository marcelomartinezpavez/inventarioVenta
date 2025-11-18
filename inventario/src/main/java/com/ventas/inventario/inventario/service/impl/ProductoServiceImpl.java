package com.ventas.inventario.inventario.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ventas.inventario.inventario.dto.CategoriaDTO;
import com.ventas.inventario.inventario.dto.ProductoDTO;
import com.ventas.inventario.inventario.model.Producto;
import com.ventas.inventario.inventario.repository.ProductoRepository;
import com.ventas.inventario.inventario.service.ProductoService;

@Service
public class ProductoServiceImpl implements ProductoService {

    @Autowired
    ProductoRepository productoRepository;

    public ResponseEntity getAll() {
        System.out.println("getAll");
        try {
            List<Producto> resp = productoRepository.findAll();
            System.out.println("getAllProductos");
            System.out.println(resp.size());
            List<ProductoDTO> productoDTOs = new ArrayList<>();
            resp.forEach(producto -> {
                ProductoDTO productoDTO = new ProductoDTO();
                productoDTO.setId(producto.getId());
                productoDTO.setDescripcion(producto.getDescripcion());
                productoDTO.setDescripcionCategoria(producto.getCategoria().getDescripcion());
                productoDTO.setIdCategoria(producto.getCategoria().getId());
                productoDTO.setImagen(producto.getImagen());
                productoDTO.setNombre(producto.getNombre());
                productoDTO.setNombreCategoria(producto.getCategoria().getNombre());
                productoDTO.setPrecio(producto.getPrecio());
                productoDTO.setStock(producto.getStock());
                productoDTO.setUnidadMedida(producto.getUnidadMedida());
                System.out.println("----------------------------");
                System.out.println("Categoría: " + producto.getCategoria().getNombre());
                System.out.println("----------------------------");
                productoDTOs.add(productoDTO);
            });

            return new ResponseEntity<>(productoDTOs, HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity createProducto(Producto newProducto) {
        productoRepository.save(newProducto);
        return new ResponseEntity(newProducto, HttpStatus.OK);

    }

    public Optional<Producto> buscarPorId(Long id) {
        return productoRepository.findById(id);
    }

    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }

    public List<Producto> buscarPorNombreOCategoria(String termino) {
        return productoRepository.findByNombreContainingIgnoreCaseOrCategoria_NombreContainingIgnoreCase(termino,
                termino);

    }

}
