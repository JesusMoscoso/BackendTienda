package com.tienda.clientes.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tienda.clientes.models.Cliente;

public interface ClienteDao extends JpaRepository<Cliente,Long> {
    
}
