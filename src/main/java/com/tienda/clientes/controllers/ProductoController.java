package com.tienda.clientes.controllers;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tienda.clientes.dtos.ProductoDto;
import com.tienda.clientes.models.Categoria;
import com.tienda.clientes.models.Producto;
import com.tienda.clientes.services.CategoriaService;
import com.tienda.clientes.services.ProductoService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;



@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    //ahora en el controler inyectamos las dependencias de producto service
    @Autowired
    private ProductoService service;

    @Autowired
    private CategoriaService serviceCategoria;
    
    //obtener la lista de productos
    @GetMapping("/listar")
    public ResponseEntity<List<Producto>>listarProductos(){
        try {
            return new ResponseEntity<>(service.findAll(),HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    //guardar un producto
   @PostMapping("/guardar")
    public ResponseEntity<Producto> guardarProducto(@RequestBody ProductoDto dto) {
        try {
            Producto productoGuardado = service.save(dto);
            return new ResponseEntity<>(productoGuardado, HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    
@PutMapping("/actualizar/{id}")
public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @RequestBody ProductoDto dto) {
    Producto producto = service.findById(id);
    if (producto == null) return ResponseEntity.notFound().build();

    Categoria categoria = serviceCategoria.findById(dto.getCategoriaId());
    if (categoria == null) return ResponseEntity.notFound().build();

    producto.setNombre(dto.getNombre());
    producto.setPrecio(dto.getPrecio());
    producto.setImagen(dto.getImagen());
    producto.setCategoria(categoria);

    return new ResponseEntity<>(service.update(producto), HttpStatus.OK);
}



    //delete
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        try {
            service.delete(id);               
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build(); 
        }
    }

    //obtener por id
    @GetMapping("/{id}")
        public ResponseEntity<Producto> obtenerProductoPorId(@PathVariable Long id) {
        try {
            Producto producto = service.findById(id);
            if (producto == null) {
                return ResponseEntity.notFound().build(); // 404 si no existe
            }
            return ResponseEntity.ok(producto); // devuelve el producto
        } catch (Exception e) {
            return ResponseEntity.status(500).build(); // error del servidor
        }
    }
    


}
