package com.pfbf.msProductos.service.impl;

import com.pfbf.msProductos.dto.CrearComercioDTO;
import com.pfbf.msProductos.dto.GetComercioDTO;
import com.pfbf.msProductos.model.Comercios;
import com.pfbf.msProductos.repository.ComercioRepo;
import com.pfbf.msProductos.service.ComercioServices;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ComercioServiceImpl implements ComercioServices {
    private final ComercioRepo comercioRepository;

    @Override
    public GetComercioDTO crearComercio(CrearComercioDTO nuevoComercio) {
        Comercios comercio = new Comercios(nuevoComercio);
        comercioRepository.save(comercio);
        return new GetComercioDTO(comercio);
    }

    @Override
    public GetComercioDTO buscarComercio(Integer id) {
        GetComercioDTO comercio = new GetComercioDTO(comercioRepository.findById(id).orElseThrow(() -> new RuntimeException("Comercio no encontrado")));
        return comercio;
    }

    @Override
    public GetComercioDTO actualizarComercio(Integer id, CrearComercioDTO comercio) {
        Comercios comercio1 = comercioRepository.findById(id).orElseThrow(() -> new RuntimeException("Comercio no encontrado"));
        comercio1.setNombre(comercio.getNombre());
        comercio1.setTelefono(comercio.getTelefono());
        comercio1.setCodigo(comercio.getCodigo());
        comercio1.setEmail(comercio.getEmail());
        comercioRepository.save(comercio1);
        return new GetComercioDTO(comercio1);
    }

    @Override
    public void eliminarComercio(Integer id) {
        Comercios comercio = comercioRepository.findById(id).orElseThrow(() -> new RuntimeException("Comercio no encontrado"));
        comercio.setEstado(false);
        comercioRepository.save(comercio);
    }

    @Override
    public Set<GetComercioDTO> traerTodosLosComercios() {
        return comercioRepository.findAll().stream().map(GetComercioDTO::new).collect(Collectors.toSet());
    }
}
