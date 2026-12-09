
package com.techlab.ecommerce.gestion.repository;

import com.techlab.ecommerce.gestion.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}