package com.pfbf.msProductos.service.impl;

import com.pfbf.msProductos.dto.CrearProductoDTO;
import com.pfbf.msProductos.dto.GetProductoDTO;
import com.pfbf.msProductos.model.Productos;
import com.pfbf.msProductos.repository.ProductosRepo;
import com.pfbf.msProductos.service.ProductosService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductosServiceImpl implements ProductosService {
    private final ProductosRepo productosRepository;

    @Override
    public Set<GetProductoDTO> traerTodosLosProductos(int page, int size) {
        Pageable pageable = PageRequest.of(page,size);
        return productosRepository.findAll(pageable).stream().map(GetProductoDTO::new).collect(Collectors.toSet());
    }

    @Override
    public GetProductoDTO crearProducto(CrearProductoDTO nuevoProducto) {
        return new GetProductoDTO(productosRepository.save(new Productos(nuevoProducto)));
    }

    @Override
    public GetProductoDTO buscarProducto(Integer id) {
        try {
            Productos p = productosRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
            return new GetProductoDTO(p);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public GetProductoDTO actualizarStock(Integer id, Integer cantidad) {
        Productos p = productosRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        p.setStock(p.getStock() + cantidad);
        return new GetProductoDTO(productosRepository.save(p));
    }

    @Override
    public GetProductoDTO actualizarPrecio(Integer id, Double precio) {
        Productos p = productosRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        p.setPrecio(precio);
        return new GetProductoDTO(productosRepository.save(p));
    }

    @Override
    public void eliminarProducto(Integer id) {
        Productos p = productosRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        productosRepository.delete(p);
    }
}
