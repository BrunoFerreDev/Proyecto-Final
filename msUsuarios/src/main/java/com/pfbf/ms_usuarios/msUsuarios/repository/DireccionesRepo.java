package com.pfbf.ms_usuarios.msUsuarios.repository;

import com.pfbf.ms_usuarios.msUsuarios.model.Direcciones;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DireccionesRepo extends JpaRepository<Direcciones, Integer> {
}
