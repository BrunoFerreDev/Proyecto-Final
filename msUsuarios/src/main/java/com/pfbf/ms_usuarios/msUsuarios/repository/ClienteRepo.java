package com.pfbf.ms_usuarios.msUsuarios.repository;

import com.pfbf.ms_usuarios.msUsuarios.model.subModel.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepo extends JpaRepository<Clientes, Integer> {
}
