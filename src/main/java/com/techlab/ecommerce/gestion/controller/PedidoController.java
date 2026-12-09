
package com.techlab.ecommerce.gestion.controller;

import com.techlab.ecommerce.gestion.dto.request.LineaPedidoRequest;
import com.techlab.ecommerce.gestion.dto.request.PedidoRequest;
import com.techlab.ecommerce.gestion.dto.response.PedidoResponse;
import com.techlab.ecommerce.gestion.exception.RecursoNoEncontradoException;
import com.techlab.ecommerce.gestion.model.LineaPedido;
import com.techlab.ecommerce.gestion.model.Pedido;
import com.techlab.ecommerce.gestion.model.Producto;
import com.techlab.ecommerce.gestion.repository.ProductoRepository;
import com.techlab.ecommerce.gestion.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final ProductoRepository productoRepo;

    public PedidoController(PedidoService pedidoService, ProductoRepository productoRepo) {
        this.pedidoService = pedidoService;
        this.productoRepo = productoRepo;
    }

    @PostMapping
    public ResponseEntity<PedidoResponse> crear(@Valid @RequestBody PedidoRequest request) {
        List<LineaPedido> lineas = new ArrayList<>();
        for (LineaPedidoRequest lr : request.getLineas()) {
            Producto p = productoRepo.findById(lr.getProductoId())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "Producto no encontrado con ID: " + lr.getProductoId()));
            lineas.add(new LineaPedido(p, lr.getCantidad()));
        }
        Pedido creado = pedidoService.crearPedido(lineas);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(PedidoResponse.from(creado));
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponse>> listar() {
        List<PedidoResponse> lista = pedidoService.listarTodos()
                .stream()
                .map(PedidoResponse::from)
                .toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> buscar(@PathVariable Long id) {
        Pedido p = pedidoService.buscarPorId(id);
        return ResponseEntity.ok(PedidoResponse.from(p));
    }
}

