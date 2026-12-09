
package com.techlab.ecommerce.gestion.controller;

import com.techlab.ecommerce.gestion.dto.request.ProductoRequest;
import com.techlab.ecommerce.gestion.dto.response.ProductoResponse;
import com.techlab.ecommerce.gestion.model.Producto;
import com.techlab.ecommerce.gestion.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<List<ProductoResponse>> listar() {
        List<ProductoResponse> lista = productoService.listar()
                .stream()
                .map(ProductoResponse::from)
                .toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponse> buscar(@PathVariable Long id) {
        Producto p = productoService.buscarPorId(id);
        return ResponseEntity.ok(ProductoResponse.from(p));
    }

    @PostMapping
    public ResponseEntity<ProductoResponse> crear(@Valid @RequestBody ProductoRequest request) {
        Producto creado = productoService.crear(request.toEntity());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ProductoResponse.from(creado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProductoRequest request) {
        Producto actualizado = productoService.actualizar(id, request.toEntity());
        return ResponseEntity.ok(ProductoResponse.from(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
