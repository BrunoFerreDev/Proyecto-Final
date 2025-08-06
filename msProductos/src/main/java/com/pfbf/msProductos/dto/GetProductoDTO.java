package com.pfbf.msProductos.dto;

import com.pfbf.msProductos.model.Productos;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@NoArgsConstructor
@Data
public class GetProductoDTO {
    private Integer id;
    private String codigo;
    private String nombre;
    private Double precio;
    private Integer stock;
    private String descripcion;
    private String imagen;
    private String categoria;
    private Boolean activo;
    private Date fechaAlta;
    private Integer id_comercio;
    public GetProductoDTO(Productos p) {
        this.id = p.getId();
        this.codigo = p.getCodigo();
        this.nombre = p.getNombre();
        this.precio = p.getPrecio();
        this.stock = p.getStock();
        this.descripcion = p.getDescripcion();
        this.imagen = p.getImagen();
        this.categoria = p.getCategoria();
        this.activo = p.getActivo();
        this.fechaAlta = p.getFechaAlta();
        this.id_comercio = p.getComercio().getId();
    }
}
