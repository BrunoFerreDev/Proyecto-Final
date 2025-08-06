package com.pfbf.ms_usuarios.msUsuarios.model;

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
@Table(name = "direcciones")
public class Direcciones {
    @Id
    private Integer id;
    private String calle;
    private String numero;
    private String barrio;
    private String estado;
    private Integer id_cliente;
}
