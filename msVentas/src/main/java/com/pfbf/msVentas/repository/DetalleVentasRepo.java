package com.pfbf.msVentas.repository;

import com.pfbf.msVentas.model.DetallesVentas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleVentasRepo extends JpaRepository<DetallesVentas, Integer> {
}
