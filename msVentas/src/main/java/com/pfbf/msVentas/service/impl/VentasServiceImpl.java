package com.pfbf.msVentas.service.impl;

import com.pfbf.msVentas.dto.CrearDetallesDTO;
import com.pfbf.msVentas.dto.CrearVentasDTO;
import com.pfbf.msVentas.dto.GetDetallesVentasDTO;
import com.pfbf.msVentas.dto.GetVentasDTO;
import com.pfbf.msVentas.model.DetallesVentas;
import com.pfbf.msVentas.model.Ventas;
import com.pfbf.msVentas.repository.DetalleVentasRepo;
import com.pfbf.msVentas.repository.VentasRepo;
import com.pfbf.msVentas.service.VentasService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VentasServiceImpl implements VentasService {
    private final VentasRepo ventasRepo;
    private final DetalleVentasRepo detalleVentasRepo;

    @Override
    public GetVentasDTO generar(CrearVentasDTO venta) {
        Ventas ventas = crearVentas(venta);
        crearDetalles(venta.getDetalles());
        return new GetVentasDTO(ventas);
    }

    @Override
    public GetVentasDTO obtener(Integer id) {
        Ventas ventas = ventasRepo.findById(id).orElse(null);
        return new GetVentasDTO(ventas);
    }

    @Override
    public Set<GetVentasDTO> obtenerTodos() {
        return ventasRepo.findAll().stream().map(GetVentasDTO::new).collect(Collectors.toSet());
    }

    public Ventas crearVentas(CrearVentasDTO dtoVentas) {
        Ventas ventas = new Ventas(dtoVentas);
        ventasRepo.save(ventas);
        return ventas;
    }

    public GetDetallesVentasDTO crearDetalles(CrearDetallesDTO dtoDetalles) {
        DetallesVentas detallesVentas = new DetallesVentas(dtoDetalles);
        detalleVentasRepo.save(detallesVentas);
        return new GetDetallesVentasDTO(detallesVentas);
    }
}
