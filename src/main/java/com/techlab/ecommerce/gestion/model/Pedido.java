
package com.techlab.ecommerce.gestion.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id")
    private List<LineaPedido> lineas = new ArrayList<>();

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    public Pedido() {}

    public Long getId() { return id; }
    public List<LineaPedido> getLineas() { return lineas; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }

    public void setLineas(List<LineaPedido> lineas) {
        this.lineas = lineas;
    }

    public void agregarLinea(LineaPedido linea) {
        this.lineas.add(linea);
    }

    public Double calcularTotal() {
        return lineas.stream()
                .mapToDouble(l -> l.getProducto().getPrecio() * l.getCantidad())
                .sum();
    }
}
