package com.tienda.clientes.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tienda.clientes.dtos.CategoriaDto;
import com.tienda.clientes.models.Categoria;
import com.tienda.clientes.services.CategoriaService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/categorias")
public class CategoriaController {

  @Autowired
  private CategoriaService service;

  //obtener la lista de categorias
    @GetMapping("/listar")
    public ResponseEntity<List<Categoria>> listarCategorias() {
       try {
            return new ResponseEntity<>(service.findAll(),HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id){
        try {
            service.delete(id);
                       return ResponseEntity.noContent().build();
        }catch (Exception e) {
            return ResponseEntity.status(500).build(); 
        }
    }

    //guardar una categoria 
    @PostMapping("/guardar")
    public ResponseEntity<Categoria> guardarCategoria(@RequestBody CategoriaDto dto) {
        try {
            Categoria categoriaGuardado = service.save(dto);
            return new ResponseEntity<>(categoriaGuardado, HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}
