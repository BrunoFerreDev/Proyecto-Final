package com.pfbf.ms_usuarios.msUsuarios.controller;

import com.pfbf.ms_usuarios.msUsuarios.dto.CrearUsuariosDTO;
import com.pfbf.ms_usuarios.msUsuarios.dto.GetUsuariosDTO;
import com.pfbf.ms_usuarios.msUsuarios.service.UsuariosService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuariosController {
    private final UsuariosService usuariosService;

    @PostMapping
    public ResponseEntity<GetUsuariosDTO> crearUsuario(@RequestBody CrearUsuariosDTO usuario) {
        return ResponseEntity.ok().body(usuariosService.crearUsuario(usuario));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetUsuariosDTO> obtenerUsuario(@PathVariable Integer id) {
        return ResponseEntity.ok().body(usuariosService.obtenerUsuario(id));
    }

    @PutMapping("/actualizar/admin")
    public ResponseEntity<String> actualizarAdminitratativo(@RequestParam Integer id, @RequestParam String email) {
        return ResponseEntity.ok().body(usuariosService.actualizarAdministrativo(id, email));
    }

    @PutMapping("/actualizar/cliente")
    public ResponseEntity<GetUsuariosDTO> actualizarCliente(@RequestParam Integer id, @RequestParam String email) {
        return ResponseEntity.ok().body(usuariosService.actualizarCliente(id, email));
    }
}
