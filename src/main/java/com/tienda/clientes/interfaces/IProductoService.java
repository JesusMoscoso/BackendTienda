package com.tienda.clientes.interfaces;

import java.util.List;

import com.tienda.clientes.dtos.ProductoDto;
import com.tienda.clientes.models.Producto;

public interface IProductoService {

    //guardar 
    public Producto save(ProductoDto producto);

    //obtener por id
    public Producto findById(Long id);

    //listar la lista de productos
    public List<Producto> findAll();

    //eliminar
    public void delete(Long id);

    //editar 
    public Producto update(Producto producto);


}
