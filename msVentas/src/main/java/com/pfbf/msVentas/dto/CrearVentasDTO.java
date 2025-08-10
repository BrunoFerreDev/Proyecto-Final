package com.pfbf.msVentas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Date;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CrearVentasDTO {
    private String nroFactura;
    private String estado;
    private String estadoPago;
    private Date fechaPago;
    private Integer id_cliente;
    private Long idComercioH;
    private CrearDetallesDTO detalles;
}
