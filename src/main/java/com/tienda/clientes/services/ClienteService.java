package com.tienda.clientes.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tienda.clientes.dao.ClienteDao;
import com.tienda.clientes.dtos.ClienteDto;
import com.tienda.clientes.interfaces.IClienteService;
import com.tienda.clientes.models.Cliente;

@Service
public class ClienteService implements IClienteService{

    @Autowired
    private ClienteDao clienteDao;
    
    @Override
    public List<Cliente> findAll() {
       return clienteDao.findAll();
    }

    @Override
    public Cliente save(ClienteDto dto) {
        System.out.println("DTO recibido: " + dto);
        Cliente cliente = new Cliente();
        cliente.setNombre(dto.getNombre());
        cliente.setApellido(dto.getApellido());
        cliente.setTelefono(dto.getTelefono());
        return clienteDao.save(cliente);
    }
    
}
