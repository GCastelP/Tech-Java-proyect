
package com.techlab.ecommerce.gestion.repository;

import com.techlab.ecommerce.gestion.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto> findByNombreIgnoreCase(String nombre);

    List<Producto> findByStockGreaterThan(int stock);
}