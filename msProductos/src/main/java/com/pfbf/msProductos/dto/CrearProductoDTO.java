package com.pfbf.msProductos.dto;

import com.pfbf.msProductos.model.Comercios;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Valid
public class CrearProductoDTO {
    private String codigo;
    private String nombre;
    private Double precio;
    private Integer stock;
    private String descripcion;
    private String imagen;
    private String categoria;
    private Boolean activo;
    private Date fechaAlta;
    private Comercios id_comercio;
}
