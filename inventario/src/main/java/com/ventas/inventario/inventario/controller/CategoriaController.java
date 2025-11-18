package com.ventas.inventario.inventario.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ventas.inventario.inventario.model.Categoria;
import com.ventas.inventario.inventario.repository.CategoriaRepository;
import com.ventas.inventario.inventario.service.CategoriaService;

@Controller
@RequestMapping("/api/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping(path = "/all", produces = "application/json")
    @CrossOrigin(origins = "*") // Permite peticiones desde cualquier origen
    public ResponseEntity getAllCategorias() {
        System.out.println("GET ALL CATEGORIAS");
        try {
            return categoriaService.getAllCategorias();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

}
