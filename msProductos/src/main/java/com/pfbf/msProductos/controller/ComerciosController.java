package com.pfbf.msProductos.controller;

import com.pfbf.msProductos.dto.CrearComercioDTO;
import com.pfbf.msProductos.dto.GetComercioDTO;
import com.pfbf.msProductos.service.ComercioServices;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/comercios")
@RequiredArgsConstructor
public class ComerciosController {
    private final ComercioServices comercioServices;

    @PostMapping
    public ResponseEntity<GetComercioDTO> crearComercio(@RequestBody CrearComercioDTO comercio) {
        return ResponseEntity.ok().body(comercioServices.crearComercio(comercio));
    }

    @GetMapping
    public ResponseEntity<Set<GetComercioDTO>> traerTodosLosComercios() {
        return ResponseEntity.ok().body(comercioServices.traerTodosLosComercios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetComercioDTO> buscarComercio(@PathVariable Integer id) {
        return ResponseEntity.ok().body(comercioServices.buscarComercio(id));
    }

    @PutMapping
    public ResponseEntity<GetComercioDTO> actualizarComercio(@RequestParam Integer id, @RequestBody CrearComercioDTO comercio) {
        return ResponseEntity.ok().body(comercioServices.actualizarComercio(id, comercio));
    }

    @DeleteMapping("/eliminar")
    public ResponseEntity<Void> eliminarComercio(@RequestParam Integer id) {
        comercioServices.eliminarComercio(id);
        return ResponseEntity.noContent().build();
    }
}
