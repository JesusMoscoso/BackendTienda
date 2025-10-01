package com.tienda.clientes.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tienda.clientes.dao.CategoriaDao;
import com.tienda.clientes.dtos.CategoriaDto;
import com.tienda.clientes.interfaces.ICategoriaService;
import com.tienda.clientes.models.Categoria;


@Service
public class CategoriaService implements ICategoriaService {

    @Autowired 
    private CategoriaDao categoriaDao; 

    public Categoria save(CategoriaDto dto) {
        System.out.println("DTO recibido: " + dto);
        Categoria categoria = new Categoria();
        categoria.setNombre(dto.getNombre());
        return categoriaDao.save(categoria);
    }

    @Override
    public Categoria findById(Long id) {
       return categoriaDao.findById(id).orElse(null);
    }

    @Override
    public List<Categoria> findAll() {
        return categoriaDao.findAll();
    }

    @Override
    public void delete(Long id) {
        categoriaDao.deleteById(id);
    }
    
}
