package com.thawanlc.api_conveniencia.mapper;

import org.springframework.stereotype.Component;

import com.thawanlc.api_conveniencia.dto.ProdutoRequest;
import com.thawanlc.api_conveniencia.dto.ProdutoResponse;
import com.thawanlc.api_conveniencia.models.Produto;

@Component
public class ProdutoMapper {
    
    public static ProdutoResponse toResponse(Produto p) {
        return new ProdutoResponse(
            p.getId(),
            p.getCodigoBarras(),
            p.getNome(),
            p.getPreco(),
            p.getQuantidadeEstoque(),
            p.isDesativado()
        );
    }

    public static Produto toEntity(ProdutoRequest request) {
        Produto produto = new Produto();
        produto.setCodigoBarras(request.codigoBarras());
        produto.setNome(request.nome());
        produto.setPreco(request.preco());
        return produto;
    }


}
