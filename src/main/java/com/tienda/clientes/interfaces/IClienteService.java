package com.tienda.clientes.interfaces;

import java.util.List;

import com.tienda.clientes.dtos.ClienteDto;
import com.tienda.clientes.models.Cliente;

public interface IClienteService {

    //hacemos las firmas

    //listar los cliente
    public List<Cliente>findAll();
    
    //guardar un cliente
    public Cliente save (ClienteDto categoria);

    
}
