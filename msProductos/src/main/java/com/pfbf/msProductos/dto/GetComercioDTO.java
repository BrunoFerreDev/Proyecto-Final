package com.pfbf.msProductos.dto;

import com.pfbf.msProductos.model.Comercios;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class GetComercioDTO {
    private Integer id;
    private String nombre;
    private String codigo;
    private String email;
    private String telefono;
    private Boolean estado;
    public GetComercioDTO(Comercios c) {
        this.id = c.getId();
        this.nombre = c.getNombre();
        this.codigo = c.getCodigo();
        this.email = c.getEmail();
        this.telefono = c.getTelefono();
        this.estado = c.getEstado();
    }
}
