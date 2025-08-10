package com.pfbf.msVentas.controller;

import com.pfbf.msVentas.dto.CrearVentasDTO;
import com.pfbf.msVentas.dto.GetVentasDTO;
import com.pfbf.msVentas.service.VentasService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/ventas")
@RequiredArgsConstructor
public class VentasController {
    private final VentasService ventasService;

    @PostMapping
    public ResponseEntity<GetVentasDTO> nuevaVenta(@RequestBody CrearVentasDTO ventas) {
        return ResponseEntity.ok(ventasService.generar(ventas));
    }

    @GetMapping
    public ResponseEntity<Set<GetVentasDTO>> obtenerTodasVentas() {
        return ResponseEntity.ok(ventasService.obtenerTodos());
    }
    @GetMapping("/{id}")
    public ResponseEntity<GetVentasDTO> obtenerVenta(@PathVariable Integer id) {
        return ResponseEntity.ok(ventasService.obtener(id));
    }

}
