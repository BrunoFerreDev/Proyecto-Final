package com.pfbf.msVentas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
    private Integer id_ventas;
    private Integer id_producto;
}
