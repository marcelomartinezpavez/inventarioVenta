package com.ventas.inventario.inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import com.ventas.inventario.inventario.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    @Override
    Optional<Producto> findById(Long aLong);

    // List<Producto>
    // findByNombreContainingIgnoreCaseOrCategoriaContainingIgnoreCase(String
    // termino, String termino2);
    List<Producto> findByNombreContainingIgnoreCaseOrCategoria_NombreContainingIgnoreCase(String termino,
            String termino2);

}