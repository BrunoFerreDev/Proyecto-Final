package com.pfbf.ms_usuarios.msUsuarios.service;

import com.pfbf.ms_usuarios.msUsuarios.dto.CrearUsuariosDTO;
import com.pfbf.ms_usuarios.msUsuarios.dto.GetUsuariosDTO;
import com.pfbf.ms_usuarios.msUsuarios.model.Usuarios;
import com.pfbf.ms_usuarios.msUsuarios.model.subModel.Administrativos;
import com.pfbf.ms_usuarios.msUsuarios.model.subModel.Clientes;
import com.pfbf.ms_usuarios.msUsuarios.repository.AdministrativoRepo;
import com.pfbf.ms_usuarios.msUsuarios.repository.ClienteRepo;
import com.pfbf.ms_usuarios.msUsuarios.repository.DireccionesRepo;
import com.pfbf.ms_usuarios.msUsuarios.repository.UsuariosRepo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@RequiredArgsConstructor
public class UsuariosServicesImpl implements UsuariosService {
    private final UsuariosRepo usuariosRepo;
    private final AdministrativoRepo administrativoRepo;
    private final DireccionesRepo direccionesRepo;
    private final ClienteRepo clienteRepo;
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public String actualizarAdministrativo(Integer id, String email) {
        Usuarios usuario = usuariosRepo.findByIdAndEmail(id, email);

        if (usuario != null && !(usuario instanceof Administrativos)) {
            // Convertir en Administrativo manteniendo el mismo ID
            Administrativos admin = new Administrativos(usuario.getId(), "CODIGO_ADMINISTRATIVO");
            // Repositorio específico de administrativos
            administrativoRepo.save(admin);
            return "ADMINISTRATIVO CREADO";
        }

        return "USUARIO NO ENCONTRADO O YA ADMINISTRATIVO";
    }


    @Override
    public GetUsuariosDTO crearUsuario(CrearUsuariosDTO usuario) {
        Usuarios usuarios = new Usuarios();
        usuarios.setPassword(Random.from(new Random()).toString());
        usuarios.setEmail(usuario.email());
        usuarios.setNombres(usuario.nombres());
        usuarios.setApellidos(usuario.apellidos());
        usuarios.setDni(usuario.dni());
        usuarios.setTelefono(usuario.telefono());
        usuarios.setEstado(true);
        usuarios.setFechaAlta(new java.util.Date());
        usuariosRepo.save(usuarios);
        return new GetUsuariosDTO(usuarios);
    }

    @Override
    public GetUsuariosDTO actualizarCliente(Integer id, String email) {
        Usuarios newCliente = usuariosRepo.findByIdAndEmail(id, email);
        if (newCliente != null) {
            Clientes cliente = new Clientes();
            clienteRepo.saveAndFlush(cliente);
            return new GetUsuariosDTO(cliente);
        }
        return new GetUsuariosDTO(false);
    }

    @Override
    public GetUsuariosDTO obtenerUsuario(Integer id) {
        Usuarios usuarios = usuariosRepo.findById(id).orElse(null);
        if (usuarios == null) {
            return new GetUsuariosDTO(false);
        } else {
            return new GetUsuariosDTO(usuarios);
        }
    }
}
