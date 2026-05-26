package com.thawanlc.api_conveniencia.dto;

import java.math.BigDecimal;

public record ProdutoResponse(
    Long id,
    String codigoBarras,
    String nome,
    BigDecimal preco,
    int quantidadeEstoque,
    boolean desativado
) {
    
}
