package com.pfbf.msProductos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "comercios")
public class Comercios {
    @Id
    private Integer id;
    @Column(length = 50, nullable = false, unique = true)
    private String nombre;
    @Column(unique = true, nullable = false)
    private String codigo;
    @Column(unique = true, nullable = false)
    @Email
    private String email;
    private String telefono;
    private Boolean estado;
}
