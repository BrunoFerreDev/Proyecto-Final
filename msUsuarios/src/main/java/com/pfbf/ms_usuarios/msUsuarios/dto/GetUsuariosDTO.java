package com.pfbf.ms_usuarios.msUsuarios.dto;

import com.pfbf.ms_usuarios.msUsuarios.model.Usuarios;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetUsuariosDTO {
    private Integer id;
    private String email;
    private String nombres, apellidos;
    private String dni, telefono;

    public GetUsuariosDTO(Usuarios usuarios) {
        this.id = usuarios.getId();
        this.email = usuarios.getEmail();
        this.nombres = usuarios.getNombres();
        this.apellidos = usuarios.getApellidos();
        this.dni = usuarios.getDni();
        this.telefono = usuarios.getTelefono();
    }

    public GetUsuariosDTO(boolean b) {
        this.nombres = "No se puede obtener";
        this.email = "No se puede obtener";
        this.nombres = "No se puede obtener";
        this.apellidos = "No se puede obtener";
        this.dni = "No se puede obtener";
        this.telefono = "No se puede obtener";
    }
}
