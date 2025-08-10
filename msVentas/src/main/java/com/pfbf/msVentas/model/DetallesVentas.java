package com.pfbf.msVentas.model;

import com.pfbf.msVentas.dto.CrearDetallesDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "detalles_ventas")
public class DetallesVentas {
    @Id
    private Integer id;
    private Integer cantidad;
    private Double precioUnitario;
    private Double subTotal;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_ventas")
    private Ventas ventas;
    private Integer id_producto;

    public DetallesVentas(CrearDetallesDTO crearDTO) {
        this.cantidad = crearDTO.getCantidad();
        this.precioUnitario = crearDTO.getPrecioUnitario();
        this.subTotal = crearDTO.getSubTotal();
        this.id_producto = crearDTO.getId_producto();
        this.ventas = crearDTO.getVentas();

    }
}
