package com.pfbf.msVentas.model;

import com.pfbf.msVentas.dto.CrearVentasDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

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
    private Long idComercioH;
    @OneToMany(mappedBy = "ventas",fetch = FetchType.LAZY)
    private Set<DetallesVentas> detallesVentas = new HashSet<>();

    public Ventas(Date fecha, String nroFactura, String estado, String estadoPago, Date fechaPago, Integer id_cliente, Long idComercioH) {
        this.fecha = fecha;
        this.nroFactura = nroFactura;
        this.estado = estado;
        this.estadoPago = estadoPago;
        this.fechaPago = fechaPago;
        this.id_cliente = id_cliente;
        this.idComercioH = idComercioH;
    }
    public Ventas(CrearVentasDTO dtoVentas){
        this.fecha = new Date();
        this.nroFactura = dtoVentas.getNroFactura();
        this.estado = dtoVentas.getEstado();
        this.estadoPago = dtoVentas.getEstadoPago();
        this.fechaPago = dtoVentas.getFechaPago();
        this.id_cliente = dtoVentas.getId_cliente();
        this.idComercioH = dtoVentas.getIdComercioH();
    }
}
