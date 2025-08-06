package com.pfbf.msProductos.model;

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
@Table(name = "productos")
public class Productos {
    @Id
    private Integer id;
    @Column(unique = true, nullable = false)
    private String codigo;
    @Column(length = 50, nullable = false)
    private String nombre;
    private Double precio;
    private Integer stock;
    @Column(length = 200, nullable = false)
    private String descripcion;
    private String imagen;
    private String categoria;
    private Boolean activo;
    private Date fechaAlta;
    private Integer id_comercio;
}
