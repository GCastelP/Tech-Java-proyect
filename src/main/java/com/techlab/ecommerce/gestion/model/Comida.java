

package com.techlab.ecommerce.gestion.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "comidas")
public class Comida extends Producto {

    @Column(name = "fecha_vencimiento", length = 20)
    private String fechaVencimiento;

    public Comida() {}

    public Comida(String nombre, Double precio, Integer stock, String fechaVencimiento) {
        super(nombre, precio, stock);
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }
}