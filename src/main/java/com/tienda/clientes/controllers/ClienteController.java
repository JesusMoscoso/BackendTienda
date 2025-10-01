package com.tienda.clientes.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tienda.clientes.dtos.ClienteDto;
import com.tienda.clientes.models.Cliente;
import com.tienda.clientes.services.ClienteService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


 

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/clientes")
public class ClienteController {
    
    @Autowired
    private ClienteService service;

    @GetMapping("/listar")
    public ResponseEntity <List<Cliente>> ListarCliente() {
       try {
            return new ResponseEntity<>(service.findAll(),HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    // guardar
    @PostMapping("/guardar")
    public ResponseEntity<Cliente> guardarCliente(@Valid @RequestBody ClienteDto dto){
        try {
            Cliente cliente = service.save(dto);
            return new ResponseEntity<>(cliente, HttpStatus.CREATED);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

  
}
