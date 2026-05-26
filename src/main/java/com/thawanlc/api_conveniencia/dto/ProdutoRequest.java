package com.thawanlc.api_conveniencia.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProdutoRequest(
    @NotBlank @Size(min = 7, max = 12) String codigoBarras,
    @NotBlank String nome,
    @NotBlank BigDecimal preco
) {
    
}
