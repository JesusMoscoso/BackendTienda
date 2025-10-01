package com.tienda.clientes.interfaces;

import java.util.List;

import com.tienda.clientes.dtos.CategoriaDto;
import com.tienda.clientes.models.Categoria;

public interface ICategoriaService {

    //guardar
    public Categoria save(CategoriaDto categoria);

    //obtener por id
    public Categoria findById(Long id);

    //lista de categorias
    public List<Categoria>findAll();

    //eliminar una categoria
    public void delete(Long id);
 
}
