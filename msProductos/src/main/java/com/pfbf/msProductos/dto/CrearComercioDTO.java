package com.pfbf.msProductos.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CrearComercioDTO {
    private String nombre;
    private String codigo;
    private String email;
    private String telefono;

}
