
package com.techlab.ecommerce.gestion.service;

import com.techlab.ecommerce.gestion.exception.RecursoNoEncontradoException;
import com.techlab.ecommerce.gestion.model.Producto;
import com.techlab.ecommerce.gestion.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepo;

    public ProductoService(ProductoRepository productoRepo) {
        this.productoRepo = productoRepo;
    }

    public List<Producto> listar() {
        return productoRepo.findAll();
    }

    public Producto buscarPorId(Long id) {
        return productoRepo.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Producto no encontrado con ID: " + id));
    }

    public Producto crear(Producto producto) {
        return productoRepo.save(producto);
    }

    public Producto actualizar(Long id, Producto datos) {
        Producto p = buscarPorId(id);
        p.setNombre(datos.getNombre());
        p.setPrecio(datos.getPrecio());
        p.setStock(datos.getStock());
        return productoRepo.save(p);
    }

    public void eliminar(Long id) {
        if (!productoRepo.existsById(id)) {
            throw new RecursoNoEncontradoException("Producto no encontrado con ID: " + id);
        }
        productoRepo.deleteById(id);
    }
}