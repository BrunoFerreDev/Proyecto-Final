package com.pfbf.msVentas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ventas")
public class Ventas {
    @Id
    private Integer id;
    private Date fecha;
    @Column(length = 100, nullable = false, unique = true)
    private String nroFactura;
    private String estado;
    private String estadoPago;
    private Date fechaPago;
    private Integer id_cliente;
}
