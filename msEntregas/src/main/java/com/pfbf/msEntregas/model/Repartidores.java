package com.pfbf.msEntregas.model;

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
@Table(name = "repartidores")
public class Repartidores {
    @Id
    private Integer id;
    private String nombre, apellidos;
    private String telefono;
    private String estado;
}
