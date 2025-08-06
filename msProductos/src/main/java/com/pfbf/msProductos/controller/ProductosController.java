package com.pfbf.msProductos.controller;

import com.pfbf.msProductos.dto.CrearProductoDTO;
import com.pfbf.msProductos.dto.GetProductoDTO;
import com.pfbf.msProductos.service.ProductosService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductosController {

    private final ProductosService productosService;

    @GetMapping
    public ResponseEntity<Set<GetProductoDTO>> traerTodosLosProductos(@RequestParam int page, @RequestParam int size) {
        return ResponseEntity.ok().body(productosService.traerTodosLosProductos(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetProductoDTO> buscarProducto(@PathVariable Integer id) {
        return ResponseEntity.ok().body(productosService.buscarProducto(id));
    }

    @PutMapping("/actualizar/stock")
    public ResponseEntity<GetProductoDTO> actualizarStock(@RequestParam Integer id, @RequestParam Integer cantidad) {
        return ResponseEntity.ok(productosService.actualizarStock(id, cantidad));
    }

    @PutMapping("/actualizar/precio")
    public ResponseEntity<GetProductoDTO> actualizarPrecio(@RequestParam Integer id, @RequestParam Double precio) {
        return ResponseEntity.ok(productosService.actualizarPrecio(id, precio));
    }

    @DeleteMapping("/eliminar")
    public ResponseEntity<Void> eliminarProducto(@RequestParam Integer id) {
        productosService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<GetProductoDTO> crearProducto(@RequestBody CrearProductoDTO nuevoProducto) {
        return ResponseEntity.ok().body(productosService.crearProducto(nuevoProducto));
    }


}
