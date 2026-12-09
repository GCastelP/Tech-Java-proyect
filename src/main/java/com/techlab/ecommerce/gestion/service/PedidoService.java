
package com.techlab.ecommerce.gestion.service;

import com.techlab.ecommerce.gestion.exception.RecursoNoEncontradoException;
import com.techlab.ecommerce.gestion.exception.StockInsuficienteException;
import com.techlab.ecommerce.gestion.model.LineaPedido;
import com.techlab.ecommerce.gestion.model.Pedido;
import com.techlab.ecommerce.gestion.model.Producto;
import com.techlab.ecommerce.gestion.repository.PedidoRepository;
import com.techlab.ecommerce.gestion.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepo;
    private final ProductoRepository productoRepo;

    public PedidoService(PedidoRepository pedidoRepo, ProductoRepository productoRepo) {
        this.pedidoRepo = pedidoRepo;
        this.productoRepo = productoRepo;
    }

    @Transactional
    public Pedido crearPedido(List<LineaPedido> lineasSolicitadas) {
        if (lineasSolicitadas == null || lineasSolicitadas.isEmpty()) {
            throw new IllegalArgumentException("El pedido debe tener al menos una línea.");
        }

        // FASE 1: validar stock de todas las líneas
        for (LineaPedido l : lineasSolicitadas) {
            Long productoId = l.getProducto().getId();
            Producto p = productoRepo.findById(productoId)
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "Producto no encontrado con ID: " + productoId));
            if (l.getCantidad() > p.getStock()) {
                throw new StockInsuficienteException(
                        "Stock insuficiente para '" + p.getNombre() +
                        "': disponible " + p.getStock() +
                        ", solicitado " + l.getCantidad());
            }
        }

        // FASE 2: descontar stock
        for (LineaPedido l : lineasSolicitadas) {
            Long productoId = l.getProducto().getId();
            Producto p = productoRepo.findById(productoId).get();
            p.reducirStock(l.getCantidad());
            productoRepo.save(p);
        }

        // FASE 3: persistir el pedido con sus líneas
        Pedido pedido = new Pedido();
        List<LineaPedido> lineasNuevas = new ArrayList<>();
        for (LineaPedido l : lineasSolicitadas) {
            Producto p = productoRepo.findById(l.getProducto().getId()).get();
            lineasNuevas.add(new LineaPedido(p, l.getCantidad()));
        }
        pedido.setLineas(lineasNuevas);
        return pedidoRepo.save(pedido);
    }

    public List<Pedido> listarTodos() {
        return pedidoRepo.findAll();
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepo.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Pedido no encontrado con ID: " + id));
    }
}