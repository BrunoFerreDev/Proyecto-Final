package com.pfbf.msVentas.dto;

import com.pfbf.msVentas.model.Ventas;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
@AllArgsConstructor
public class CrearDetallesDTO {
    private Integer cantidad;
    private Double precioUnitario;
    private Double subTotal;
    private Ventas ventas;
    private Integer id_producto;
}
