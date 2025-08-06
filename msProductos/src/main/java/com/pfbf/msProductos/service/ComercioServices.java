package com.pfbf.msProductos.service;

import com.pfbf.msProductos.dto.CrearComercioDTO;
import com.pfbf.msProductos.dto.GetComercioDTO;

import java.util.Set;

public interface ComercioServices {
    GetComercioDTO crearComercio(CrearComercioDTO nuevoComercio);
    GetComercioDTO buscarComercio(Integer id);
    GetComercioDTO actualizarComercio(Integer id, CrearComercioDTO comercio);
    void eliminarComercio(Integer id);
    Set<GetComercioDTO> traerTodosLosComercios();
}
