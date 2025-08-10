package com.pfbf.msVentas.dto;

import com.pfbf.msVentas.model.Ventas;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

@NoArgsConstructor
@Getter
public class GetVentasDTO {
    private Integer idVenta;
    private Date fecha;
    private String nroFactura;
    private String estado;
    private String estadoPago;
    private Date fechaPago;
    private Integer id_cliente;
    private Long idComercioH;
    private Set<GetDetallesVentasDTO> detallesDTO;

    public GetVentasDTO(Ventas ventas) {
        this.idVenta = ventas.getId();
        this.fecha = ventas.getFecha();
        this.nroFactura = ventas.getNroFactura();
        this.estado = ventas.getEstado();
        this.estadoPago = ventas.getEstadoPago();
        this.fechaPago = ventas.getFechaPago();
        this.id_cliente = ventas.getId_cliente();
        this.idComercioH = ventas.getIdComercioH();
        this.detallesDTO = ventas.getDetallesVentas().stream().map(GetDetallesVentasDTO::new).collect(Collectors.toSet());
    }
}
