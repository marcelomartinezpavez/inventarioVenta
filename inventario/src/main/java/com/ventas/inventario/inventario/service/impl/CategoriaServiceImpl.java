package com.ventas.inventario.inventario.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ventas.inventario.inventario.dto.CategoriaDTO;
import com.ventas.inventario.inventario.model.Categoria;
import com.ventas.inventario.inventario.repository.CategoriaRepository;
import com.ventas.inventario.inventario.service.CategoriaService;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Autowired
    CategoriaRepository repo;

    public ResponseEntity getAllCategorias() {
        System.out.println("GET CATEGORIAS SERVICE IMPL");
        List<Categoria> categorias = repo.findAll();
        System.out.println(categorias.size());
        List<CategoriaDTO> categoriaDTOs = categorias.stream()
                .map(CategoriaDTO::new)
                .collect(Collectors.toList());

        return new ResponseEntity<>(categoriaDTOs, HttpStatus.OK);

        // return new ResponseEntity(categorias, HttpStatus.OK);
    }

}
