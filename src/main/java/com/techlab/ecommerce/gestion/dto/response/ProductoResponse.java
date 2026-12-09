
package com.techlab.ecommerce.gestion.dto.response;

import com.techlab.ecommerce.gestion.model.Bebida;
import com.techlab.ecommerce.gestion.model.Comida;
import com.techlab.ecommerce.gestion.model.Producto;

public class ProductoResponse {

    private Long id;
    private String nombre;
    private Double precio;
    private Integer stock;
    private String tipo;
    private Double volumenLitros;
    private String fechaVencimiento;

    public static ProductoResponse from(Producto p) {
        ProductoResponse r = new ProductoResponse();
        r.id = p.getId();
        r.nombre = p.getNombre();
        r.precio = p.getPrecio();
        r.stock = p.getStock();

        if (p instanceof Bebida b) {
            r.tipo = "BEBIDA";
            r.volumenLitros = b.getVolumenLitros();
        } else if (p instanceof Comida c) {
            r.tipo = "COMIDA";
            r.fechaVencimiento = c.getFechaVencimiento();
        } else {
            r.tipo = "GENERICO";
        }
        return r;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public Double getPrecio() { return precio; }
    public Integer getStock() { return stock; }
    public String getTipo() { return tipo; }
    public Double getVolumenLitros() { return volumenLitros; }
    public String getFechaVencimiento() { return fechaVencimiento; }
}