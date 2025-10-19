package com.example.tienda.repository;

import com.example.tienda.model.ItemPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {
    Optional<ItemPedido> findByPedidoIdAndProductoId(Long pedidoId, Long productoId);
}
