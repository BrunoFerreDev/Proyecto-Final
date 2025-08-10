package com.pfbf.ms_usuarios.msUsuarios.model.subModel;

import com.pfbf.ms_usuarios.msUsuarios.model.Direcciones;
import com.pfbf.ms_usuarios.msUsuarios.model.Usuarios;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "clientes")
@Inheritance(strategy = InheritanceType.JOINED)
public class Clientes extends Usuarios {
    @Id
    private Integer id;
    private final String rol = "CLIENTE";

    @OneToMany(mappedBy = "clientes", fetch = FetchType.LAZY)
    private Set<Direcciones> direcciones = new HashSet<>();


}
