package com.pfbf.ms_usuarios.msUsuarios.repository;

import com.pfbf.ms_usuarios.msUsuarios.model.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuariosRepo extends JpaRepository<Usuarios, Integer> {

    Usuarios findByIdAndEmail(Integer id, String email);
}
