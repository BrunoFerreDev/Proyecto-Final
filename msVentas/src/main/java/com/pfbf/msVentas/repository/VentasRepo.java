package com.pfbf.msVentas.repository;

import com.pfbf.msVentas.model.Ventas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentasRepo extends JpaRepository<Ventas, Integer> {
}
