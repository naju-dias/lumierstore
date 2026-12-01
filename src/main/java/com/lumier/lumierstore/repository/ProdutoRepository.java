package com.lumier.lumierstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lumier.lumierstore.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    
}