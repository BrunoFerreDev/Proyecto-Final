package com.pfbf.msProductos.repository;

import com.pfbf.msProductos.model.Comercios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComercioRepo extends JpaRepository<Comercios, Integer> {
}
