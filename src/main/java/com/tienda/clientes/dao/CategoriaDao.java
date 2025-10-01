package com.tienda.clientes.dao;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tienda.clientes.models.Categoria;


public interface CategoriaDao  extends JpaRepository<Categoria,Long>{
    

  
}
