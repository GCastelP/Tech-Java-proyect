
package com.techlab.ecommerce.gestion.dto.response;

import com.techlab.ecommerce.gestion.model.LineaPedido;

public class LineaPedidoResponse {

    private Long id;
    private String productoNombre;
    private Integer cantidad;
    private Double subtotal;

    public static LineaPedidoResponse from(LineaPedido l) {
        LineaPedidoResponse r = new LineaPedidoResponse();
        r.id = l.getId();
        r.productoNombre = l.getProducto().getNombre();
        r.cantidad = l.getCantidad();
        r.subtotal = l.getSubtotal();
        return r;
    }

    public Long getId() { return id; }
    public String getProductoNombre() { return productoNombre; }
    public Integer getCantidad() { return cantidad; }
    public Double getSubtotal() { return subtotal; }
}