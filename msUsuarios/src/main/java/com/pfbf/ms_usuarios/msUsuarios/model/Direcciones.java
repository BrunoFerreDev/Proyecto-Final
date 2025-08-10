package com.pfbf.ms_usuarios.msUsuarios.model;

import com.pfbf.ms_usuarios.msUsuarios.model.subModel.Clientes;
import jakarta.persistence.*;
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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String calle;
    private String numero;
    private String barrio;
    private Boolean estado;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_cliente")
    private Clientes clientes;

    public Direcciones(String calle, String numero, String barrio, Boolean estado) {
        this.calle = calle;
        this.numero = numero;
        this.barrio = barrio;
        this.estado = estado;
    }
}
