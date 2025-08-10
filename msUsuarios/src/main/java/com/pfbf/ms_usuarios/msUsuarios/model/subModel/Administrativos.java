package com.pfbf.ms_usuarios.msUsuarios.model.subModel;

import com.pfbf.ms_usuarios.msUsuarios.model.Usuarios;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tbl_administrativos")
@Inheritance(strategy = InheritanceType.JOINED)
public class Administrativos extends Usuarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private final String rol = "ADMINISTRATIVO";
    @Column(unique = true, nullable = false)
    private String codigoAdministrativo;

    public Administrativos(Integer id, String email, String password, String nombres, String apellidos, String dni, String telefono, Boolean estado, Date fechaAlta, String codigoAdministrativo) {
        super(id, email, password, nombres, apellidos, dni, telefono, estado, fechaAlta);
        this.codigoAdministrativo = codigoAdministrativo;
    }
}
