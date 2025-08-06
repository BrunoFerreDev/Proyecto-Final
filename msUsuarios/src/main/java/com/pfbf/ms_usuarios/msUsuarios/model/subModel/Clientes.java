package com.pfbf.ms_usuarios.msUsuarios.model.subModel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "clientes")
public class Clientes {
    @Id
    private Integer id;
    private String nombre, apellidos;
    @Column(unique = true, nullable = false)
    private String dni;
    @Column(unique = true, nullable = false)
    @Email
    private String email;
    private String telefono;
    private String estado;
    private Date fechaAlta;
}
