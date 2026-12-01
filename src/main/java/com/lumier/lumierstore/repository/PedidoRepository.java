package com.lumier.lumierstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lumier.lumierstore.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    
}