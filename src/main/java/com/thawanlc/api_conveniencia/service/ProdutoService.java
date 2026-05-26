package com.thawanlc.api_conveniencia.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.thawanlc.api_conveniencia.dto.ProdutoRequest;
import com.thawanlc.api_conveniencia.dto.ProdutoResponse;
import com.thawanlc.api_conveniencia.exceptions.RegraNegocioException;
import com.thawanlc.api_conveniencia.mapper.ProdutoMapper;
import com.thawanlc.api_conveniencia.models.Produto;
import com.thawanlc.api_conveniencia.repository.ProdutoRepository;

@Service
public class ProdutoService {
    
    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoResponse criarProduto(ProdutoRequest request) {
        Produto produto = ProdutoMapper.toEntity(request);

        if(produtoRepository.existsByCodigoBarras(request.codigoBarras())) {
            throw new RegraNegocioException("Código de Barras já existente.");
        }

        if(request.codigoBarras().length() < 7) {
            throw new RegraNegocioException("Código de Barras precisa ter no mínimo 7 caracteres.");
        }

        produtoRepository.save(produto);
        return ProdutoMapper.toResponse(produto);
    }


}
