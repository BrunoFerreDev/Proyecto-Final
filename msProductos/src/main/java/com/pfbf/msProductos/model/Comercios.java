package com.pfbf.msProductos.model;

import com.pfbf.msProductos.dto.CrearComercioDTO;
import jakarta.persistence.*;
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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

    public Comercios(CrearComercioDTO comercio) {
        this.nombre = comercio.getNombre();
        this.codigo = comercio.getCodigo();
        this.email = comercio.getEmail();
        this.telefono = comercio.getTelefono();
        this.estado = true;
    }
}
