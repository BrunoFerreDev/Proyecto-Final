package com.pfbf.msVentas.service;

import com.pfbf.msVentas.dto.CrearDetallesDTO;
import com.pfbf.msVentas.dto.CrearVentasDTO;
import com.pfbf.msVentas.dto.GetVentasDTO;

import java.util.Set;

public interface VentasService {

    GetVentasDTO generar(CrearVentasDTO venta);

    GetVentasDTO obtener(Integer id);

    Set<GetVentasDTO> obtenerTodos();
}
