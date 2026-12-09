
package com.techlab.ecommerce.gestion.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "productos_genericos")
public class ProductoGenerico extends Producto {

    public ProductoGenerico() {}

    public ProductoGenerico(String nombre, Double precio, Integer stock) {
        super(nombre, precio, stock);
    }
}
