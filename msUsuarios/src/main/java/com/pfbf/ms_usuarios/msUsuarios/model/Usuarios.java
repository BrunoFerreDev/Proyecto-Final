package com.pfbf.ms_usuarios.msUsuarios.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tbl_usuarios")
@Inheritance(strategy = InheritanceType.JOINED)
public class Usuarios {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    @Email(message = "Formato de email incorrecto")
    private String email;
    private String password;
    private String nombres, apellidos;
    @Column(unique = true, nullable = false)
    private String dni, telefono;
    private Boolean estado;
    private Date fechaAlta;
}
