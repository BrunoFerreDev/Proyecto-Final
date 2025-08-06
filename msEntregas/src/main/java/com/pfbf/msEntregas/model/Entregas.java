package com.pfbf.msEntregas.model;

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
@Table(name = "entregas")
public class Entregas {
    @Id
    private Integer id;
    private Date fechaEstimada;
    private Date fechaEntrega;
    private String estado;
    private Integer id_ventas;
    private Integer id_repartidor;
}
