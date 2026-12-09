
package com.techlab.ecommerce.gestion.dto.request;

import com.techlab.ecommerce.gestion.model.Bebida;
import com.techlab.ecommerce.gestion.model.Comida;
import com.techlab.ecommerce.gestion.model.Producto;
import com.techlab.ecommerce.gestion.model.ProductoGenerico;
import jakarta.validation.constraints.*;

public class ProductoRequest {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a cero")
    private Double precio;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    // "BEBIDA", "COMIDA" o null/"GENERICO"
    private String tipo;

    // Solo si tipo = "BEBIDA"
    private Double volumenLitros;

    // Solo si tipo = "COMIDA"
    private String fechaVencimiento;

    public ProductoRequest() {}

    public Producto toEntity() {
        if ("BEBIDA".equalsIgnoreCase(tipo)) {
            return new Bebida(nombre, precio, stock, volumenLitros != null ? volumenLitros : 0.0);
        }
        if ("COMIDA".equalsIgnoreCase(tipo)) {
            return new Comida(nombre, precio, stock,
                    fechaVencimiento != null ? fechaVencimiento : "");
        }
        return new ProductoGenerico(nombre, precio, stock);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Double getVolumenLitros() { return volumenLitros; }
    public void setVolumenLitros(Double volumenLitros) { this.volumenLitros = volumenLitros; }
    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }
}