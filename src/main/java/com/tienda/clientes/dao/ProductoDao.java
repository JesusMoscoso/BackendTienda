package com.tienda.clientes.dao;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tienda.clientes.models.Producto;

public interface ProductoDao extends JpaRepository<Producto,Long> {

   

}
