package com.pfbf.msProductos.service;

import com.pfbf.msProductos.dto.CrearProductoDTO;
import com.pfbf.msProductos.dto.GetProductoDTO;

import java.util.Set;

public interface ProductosService {
    Set<GetProductoDTO> traerTodosLosProductos(int page,int size);

    GetProductoDTO crearProducto(CrearProductoDTO nuevoProducto);

    GetProductoDTO buscarProducto(Integer id);

    GetProductoDTO actualizarStock(Integer id, Integer cantidad);

    GetProductoDTO actualizarPrecio(Integer id, Double precio);

    void eliminarProducto(Integer id);
}
