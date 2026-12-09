
package com.techlab.ecommerce.gestion.dto.response;

import com.techlab.ecommerce.gestion.model.Pedido;

import java.time.LocalDateTime;
import java.util.List;

public class PedidoResponse {

    private Long id;
    private LocalDateTime fechaCreacion;
    private Double total;
    private List<LineaPedidoResponse> lineas;

    public static PedidoResponse from(Pedido p) {
        PedidoResponse r = new PedidoResponse();
        r.id = p.getId();
        r.fechaCreacion = p.getFechaCreacion();
        r.total = p.calcularTotal();
        r.lineas = p.getLineas().stream().map(LineaPedidoResponse::from).toList();
        return r;
    }

    public Long getId() { return id; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public Double getTotal() { return total; }
    public List<LineaPedidoResponse> getLineas() { return lineas; }
}