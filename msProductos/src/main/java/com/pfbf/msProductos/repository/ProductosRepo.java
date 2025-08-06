package com.pfbf.msProductos.repository;

import com.pfbf.msProductos.model.Productos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductosRepo extends JpaRepository<Productos, Integer> {
}
