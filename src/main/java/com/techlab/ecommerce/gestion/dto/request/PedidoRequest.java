
package com.techlab.ecommerce.gestion.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public class PedidoRequest {

    @NotEmpty(message = "El pedido debe tener al menos una línea")
    @Valid
    private List<LineaPedidoRequest> lineas;

    public List<LineaPedidoRequest> getLineas() { return lineas; }
    public void setLineas(List<LineaPedidoRequest> lineas) { this.lineas = lineas; }
}
