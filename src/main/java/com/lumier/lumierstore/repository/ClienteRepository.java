package com.lumier.lumierstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lumier.lumierstore.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
}