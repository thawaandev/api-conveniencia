package com.thawanlc.api_conveniencia.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProdutoRequest(
    @NotBlank @Size(min = 7) String codigoBarras,
    @NotBlank String nome,
    @NotNull BigDecimal preco
) {
    
}
