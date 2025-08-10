package com.pfbf.ms_usuarios.msUsuarios.service;

import com.pfbf.ms_usuarios.msUsuarios.dto.CrearUsuariosDTO;
import com.pfbf.ms_usuarios.msUsuarios.dto.GetUsuariosDTO;

public interface UsuariosService {
    String actualizarAdministrativo(Integer id, String email);

    GetUsuariosDTO crearUsuario(CrearUsuariosDTO usuario);

    GetUsuariosDTO actualizarCliente(Integer id, String email);

    GetUsuariosDTO obtenerUsuario(Integer id);
}
