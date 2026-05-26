package com.thawanlc.api_conveniencia.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.thawanlc.api_conveniencia.models.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    
    boolean existsByCodigoBarras(String codigoBarras);

}
