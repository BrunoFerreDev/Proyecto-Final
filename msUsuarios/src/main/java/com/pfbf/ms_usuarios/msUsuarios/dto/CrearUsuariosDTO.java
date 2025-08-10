package com.pfbf.ms_usuarios.msUsuarios.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;

@JsonPropertyOrder({"email", "nombres", "apellidos", "dni", "telefono"})
public record CrearUsuariosDTO(@NotBlank String email, @NotBlank String nombres, @NotBlank String apellidos,
                               @NotBlank String dni, @NotBlank String telefono) {

}
