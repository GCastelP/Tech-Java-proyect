
package com.techlab.ecommerce.gestion.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "bebidas")
public class Bebida extends Producto {

    @Column(name = "volumen_litros")
    private Double volumenLitros;

    public Bebida() {}

    public Bebida(String nombre, Double precio, Integer stock, Double volumenLitros) {
        super(nombre, precio, stock);
        this.volumenLitros = volumenLitros;
    }

    public Double getVolumenLitros() { return volumenLitros; }
    public void setVolumenLitros(Double volumenLitros) { this.volumenLitros = volumenLitros; }
}
