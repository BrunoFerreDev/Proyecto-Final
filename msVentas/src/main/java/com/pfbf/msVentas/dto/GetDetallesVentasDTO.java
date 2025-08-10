package com.pfbf.msVentas.dto;

import com.pfbf.msVentas.model.DetallesVentas;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
public class GetDetallesVentasDTO {
    private Integer idDetalle;
    private Integer cantidad;
    private Double precioUnitario;
    private Double subTotal;
    private Integer id_ventas;
    private Integer id_producto;

    public GetDetallesVentasDTO(DetallesVentas detallesVentas) {
        this.idDetalle = detallesVentas.getId();
        this.cantidad = detallesVentas.getCantidad();
        this.precioUnitario = detallesVentas.getPrecioUnitario();
        this.subTotal = detallesVentas.getSubTotal();
        this.id_ventas = detallesVentas.getVentas().getId();
        this.id_producto = detallesVentas.getId_producto();
    }
}
