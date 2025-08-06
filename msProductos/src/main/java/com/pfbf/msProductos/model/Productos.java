package com.pfbf.msProductos.model;

import com.pfbf.msProductos.dto.CrearProductoDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "productos")
public class Productos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(unique = true, nullable = false)
    private String codigo;
    @Column(length = 50, nullable = false)
    private String nombre;
    private Double precio;
    private Integer stock;
    @Column(length = 200, nullable = false)
    private String descripcion;
    private String imagen;
    private String categoria;
    private Boolean activo;
    private Date fechaAlta;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_comercio")
    private Comercios comercio;

    public Productos(CrearProductoDTO prducto){
        this.codigo = prducto.getCodigo();
        this.nombre = prducto.getNombre();
        this.precio = prducto.getPrecio();
        this.stock = prducto.getStock();
        this.descripcion = prducto.getDescripcion();
        this.imagen = prducto.getImagen();
        this.categoria = prducto.getCategoria();
        this.activo = prducto.getActivo();
        this.fechaAlta = prducto.getFechaAlta();
        this.comercio = prducto.getId_comercio();
    }
}
