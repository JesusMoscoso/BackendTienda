package com.tienda.clientes.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tienda.clientes.dao.CategoriaDao;
import com.tienda.clientes.dao.ProductoDao;
import com.tienda.clientes.dtos.ProductoDto;
import com.tienda.clientes.interfaces.IProductoService;
import com.tienda.clientes.models.Categoria;
import com.tienda.clientes.models.Producto;

@Service
public class ProductoService implements IProductoService {

    @Autowired
    private ProductoDao productoDao;

    @Autowired
    private CategoriaDao categoriaDao;

    public Producto save(ProductoDto dto) {
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setPrecio(dto.getPrecio());
        producto.setImagen(dto.getImagen());

        Categoria categoria = categoriaDao.findById(dto.getCategoriaId())
            .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        producto.setCategoria(categoria);

        return productoDao.save(producto);
    }

    @Override
    public Producto findById(Long id) {
       return productoDao.findById(id).orElse(null);
    }

    @Override
    public List<Producto> findAll() {
     return productoDao.findAll();
    }

    @Override
    public void delete(Long id) {
        productoDao.deleteById(id);
    }

    @Override
    public Producto update(Producto producto) {
      return productoDao.save(producto);
    }


    
}
